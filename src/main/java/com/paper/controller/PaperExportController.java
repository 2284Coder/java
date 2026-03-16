package com.paper.controller;

import com.paper.common.Result;
import com.paper.common.UserHolder;
import com.paper.entity.Paper;
import com.paper.entity.PaperSection;
import com.paper.entity.SysUser;
import com.paper.mapper.PaperSectionMapper;
import com.paper.service.PaperCollaboratorService;
import com.paper.service.PaperService;
import com.paper.service.PaperItemService;
import com.paper.dto.SelectPaperItemDTO;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfWriter;
import lombok.RequiredArgsConstructor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/papers/export")
@RequiredArgsConstructor
public class PaperExportController {

    private final PaperService paperService;
    private final PaperSectionMapper paperSectionMapper;
    private final PaperItemService paperItemService;
    private final PaperCollaboratorService paperCollaboratorService;

    private void requireLogin() {
        SysUser user = UserHolder.get();
        if (user == null) {
            throw new IllegalStateException("未登录");
        }
    }

    private void requireTeacherVersionPermission(Long paperId) {
        SysUser user = UserHolder.get();
        if (user == null) {
            throw new IllegalStateException("未登录");
        }
        if (!paperCollaboratorService.canEditPaper(paperId, user.getId())) {
            throw new IllegalStateException("无权限");
        }
    }

    private Paper getPaperOrThrow(Long paperId) {
        Paper paper = paperService.getById(paperId);
        if (paper == null) {
            throw new IllegalArgumentException("试卷不存在");
        }
        return paper;
    }

    @GetMapping("/word")
    public ResponseEntity<byte[]> exportWord(@RequestParam Long paperId, @RequestParam String version) throws Exception {
        requireLogin();
        if ("teacher".equalsIgnoreCase(version)) {
            requireTeacherVersionPermission(paperId);
        }

        Paper paper = getPaperOrThrow(paperId);

        XWPFDocument doc = new XWPFDocument();

        XWPFParagraph title = doc.createParagraph();
        XWPFRun tr = title.createRun();
        tr.setText(paper.getName() == null ? "" : paper.getName());
        tr.setBold(true);
        tr.setFontSize(16);

        if (paper.getDescription() != null && !paper.getDescription().isBlank()) {
            XWPFParagraph desc = doc.createParagraph();
            desc.createRun().setText(paper.getDescription());
        }

        List<PaperSection> sections = paperSectionMapper.listByPaperId(paperId);
        int globalNo = 1;
        for (PaperSection sec : sections) {
            XWPFParagraph sp = doc.createParagraph();
            XWPFRun sr = sp.createRun();
            sr.setText((sec.getTitle() == null ? "" : sec.getTitle()));
            sr.setBold(true);
            sr.setFontSize(13);

            List<SelectPaperItemDTO> items = paperItemService.getItems(paperId, sec.getId());
            for (SelectPaperItemDTO it : items) {
                String line = globalNo + ". " + (it.getStem() == null ? "" : it.getStem()) + "（" + (it.getScore() == null ? 0 : it.getScore()) + "分）";
                XWPFParagraph qp = doc.createParagraph();
                qp.createRun().setText(line);

                if ("teacher".equalsIgnoreCase(version)) {
                    String ans = it.getAnswer();
                    String ana = it.getAnalysis();
                    XWPFParagraph ap = doc.createParagraph();
                    ap.createRun().setText("答案：" + ((ans == null || ans.isBlank()) ? "未设置" : ans));
                    XWPFParagraph anp = doc.createParagraph();
                    anp.createRun().setText("解析：" + ((ana == null || ana.isBlank()) ? "未设置" : ana));
                }
                globalNo++;
            }
        }

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        doc.write(bos);
        doc.close();

        byte[] bytes = bos.toByteArray();
        String filename = (paper.getName() == null ? "paper" : paper.getName()) + "-" + version + ".docx";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition(filename))
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.wordprocessingml.document"))
                .body(bytes);
    }

    @GetMapping("/pdf")
    public ResponseEntity<byte[]> exportPdf(@RequestParam Long paperId, @RequestParam String version) throws Exception {
        requireLogin();
        if ("teacher".equalsIgnoreCase(version)) {
            requireTeacherVersionPermission(paperId);
        }

        Paper paper = getPaperOrThrow(paperId);

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        Document document = new Document();
        PdfWriter.getInstance(document, bos);
        document.open();

        BaseFont bf = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);
        com.lowagie.text.Font fontTitle = new com.lowagie.text.Font(bf, 16, com.lowagie.text.Font.BOLD);
        com.lowagie.text.Font font = new com.lowagie.text.Font(bf, 11, com.lowagie.text.Font.NORMAL);
        com.lowagie.text.Font fontBold = new com.lowagie.text.Font(bf, 12, com.lowagie.text.Font.BOLD);

        document.add(new Paragraph(paper.getName() == null ? "" : paper.getName(), fontTitle));
        if (paper.getDescription() != null && !paper.getDescription().isBlank()) {
            document.add(new Paragraph(paper.getDescription(), font));
        }

        List<PaperSection> sections = paperSectionMapper.listByPaperId(paperId);
        int globalNo = 1;
        for (PaperSection sec : sections) {
            document.add(new Paragraph(sec.getTitle() == null ? "" : sec.getTitle(), fontBold));
            List<SelectPaperItemDTO> items = paperItemService.getItems(paperId, sec.getId());
            for (SelectPaperItemDTO it : items) {
                String line = globalNo + ". " + (it.getStem() == null ? "" : it.getStem()) + "（" + (it.getScore() == null ? 0 : it.getScore()) + "分）";
                document.add(new Paragraph(line, font));
                if ("teacher".equalsIgnoreCase(version)) {
                    String ans = it.getAnswer();
                    String ana = it.getAnalysis();
                    document.add(new Paragraph("答案：" + ((ans == null || ans.isBlank()) ? "未设置" : ans), font));
                    document.add(new Paragraph("解析：" + ((ana == null || ana.isBlank()) ? "未设置" : ana), font));
                }
                globalNo++;
            }
        }

        document.close();

        byte[] bytes = bos.toByteArray();
        String filename = (paper.getName() == null ? "paper" : paper.getName()) + "-" + version + ".pdf";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition(filename))
                .contentType(MediaType.APPLICATION_PDF)
                .body(bytes);
    }

    private String contentDisposition(String filename) {
        String encoded = java.net.URLEncoder.encode(filename, StandardCharsets.UTF_8);
        return "attachment; filename*=UTF-8''" + encoded;
    }
}
