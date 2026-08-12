package com.nic.mparivahan.dlservices.lib.generatepdf;

import static com.nic.mparivahan.dlservices.utilities.UtilsKt.formatdate;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.List;
import com.itextpdf.text.ListItem;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.nic.mparivahan.dlservices.data.model.ResultItemSubmit;

import java.io.IOException;
import java.util.Objects;

public class PDFUtility_DLRenewal {

    public static BaseFont getBaseFont(String fontPath, String encoding, boolean isEmbedded) {
        try {
            return BaseFont.createFont(fontPath, encoding, isEmbedded);
        } catch (DocumentException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Font getFont(BaseFont baseFont, float fontSize, int style, BaseColor baseColor) {
        return new Font(baseFont, fontSize, style, baseColor);
    }

    public static PdfPTable createPDFTable(String title1, String value1, String title2, String value2, Font font, boolean borderStatus) {
        try {
            PdfPTable table = new PdfPTable(4); // 4 columns.
            table.setWidthPercentage(100); //Width 100%
            table.setSpacingBefore(1f); //Space before table
            table.setSpacingAfter(1f); //Space after table
            // Border
            int border = Rectangle.NO_BORDER;
            if (borderStatus) {
                border = Rectangle.BOX;
            }
            //Set Column widths
            float[] columnWidths = {1f, 1f, 1f, 1.4f};
            table.setWidths(columnWidths);

            if (title1 == null) {
                title1 = "";
            }
            if (value1 == null) {
                value1 = "";
            }
            if (title2 == null) {
                title2 = "";
            }
            if (value2 == null) {
                value2 = "";
            }
            PdfPCell cell1 = new PdfPCell(new Paragraph(title1, font));
            cell1.setBorderColor(BaseColor.BLACK);
            cell1.setBorder(border);
            cell1.setPadding(5);
            cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell1.setVerticalAlignment(Element.ALIGN_CENTER);

            PdfPCell cell2 = new PdfPCell(new Paragraph(value1, font));
            cell2.setBorderColor(BaseColor.BLACK);
            cell2.setBorder(border);
            cell2.setPadding(5);
            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell2.setVerticalAlignment(Element.ALIGN_CENTER);

            PdfPCell cell3 = new PdfPCell(new Paragraph(title2, font));
            cell3.setBorderColor(BaseColor.BLACK);
            cell3.setBorder(border);
            cell3.setPadding(5);
            cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell3.setVerticalAlignment(Element.ALIGN_CENTER);

            PdfPCell cell4 = new PdfPCell(new Paragraph(value2, font));
            cell4.setBorderColor(BaseColor.BLACK);
            cell4.setBorder(border);
            cell4.setPadding(5);
            cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell4.setVerticalAlignment(Element.ALIGN_CENTER);

            table.addCell(cell1);
            table.addCell(cell2);
            table.addCell(cell3);
            table.addCell(cell4);
            return table;
        } catch (DocumentException dE) {
            dE.printStackTrace();
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static PdfPTable createPDFTableInner(String title1, String title2, String title3, String title4, Font font, boolean borderStatus) {
        try {
            PdfPTable table = new PdfPTable(2); // 4 columns.
            table.setWidthPercentage(100); //Width 100%
            table.setSpacingBefore(1f); //Space before table
            table.setSpacingAfter(1f); //Space after table

            // Border
            int border = Rectangle.NO_BORDER;
            if (borderStatus) {
                border = Rectangle.BOX;
            }
            //Set Column widths
            float[] columnWidths = {1f, 1f};
            table.setWidths(columnWidths);


            PdfPCell cell1 = new PdfPCell(new Paragraph("Applicant Address:", font));
            cell1.setBorderColor(BaseColor.BLACK);
            cell1.setBorder(border);
            cell1.setPadding(5);
            cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell1.setVerticalAlignment(Element.ALIGN_CENTER);

            PdfPCell cell2 = new PdfPCell(new Paragraph("RTO Location :", font));
            cell2.setBorderColor(BaseColor.BLACK);
            cell2.setBorder(border);
            cell2.setPadding(5);
            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell2.setVerticalAlignment(Element.ALIGN_CENTER);

            table.addCell(cell1);
            table.addCell(cell2);
            return table;
        } catch (DocumentException dE) {
            dE.printStackTrace();
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public static PdfPTable createPDFTableInnercell(ResultItemSubmit parser, String title1, String title2, String title3, String title4, Font font, boolean borderStatus) {
        try {

            PdfPTable table_outer = new PdfPTable(1); // 4 columns.
            table_outer.setWidthPercentage(100); //Width 100%
            table_outer.setSpacingBefore(1f); //Space before table
            table_outer.setSpacingAfter(1f); //Space after table

            PdfPTable table = new PdfPTable(4); // 4 columns.
            table.setWidthPercentage(100); //Width 100%
            table.setSpacingBefore(1f); //Space before table
            table.setSpacingAfter(1f); //Space after table


            // Border
            int border = Rectangle.NO_BORDER;
            if (borderStatus) {
                border = Rectangle.BOX;
            }
            //Set Column widths
            float[] columnWidths = {1f, 1f, 1f, 1f};
            table.setWidths(columnWidths);


            //For Title

            List list1 = new List();
            list1.setListSymbol("");

            ListItem item1 = new ListItem("Application No :");
            ListItem item2 = new ListItem("Application Date :");
            ListItem item3 = new ListItem("Blood Group :");
            ListItem item4 = new ListItem("Gender :");
            ListItem item5 = new ListItem("TR Validity :");
            ListItem item6 = new ListItem("DL COVs:");

            list1.add(item1);
            list1.add(item2);
            list1.add(item3);
            list1.add(item4);
            list1.add(item5);
            list1.add(item6);


            //For Value

            List list2 = new List();
            list2.setListSymbol("");

            ListItem item10 = new ListItem(parser.getApplicationNo());

            ListItem item20;
            if (parser.getApplicationDate().isEmpty()){
                item20 = new ListItem(PDFUtility.getCurrentdate());
            }else {
                item20 = new ListItem(parser.getApplicationDate());
            }

            ListItem item30;
            if (parser.getBloodGroup().isEmpty()){
                item30 = new ListItem("NA");
            }else {
                item30 = new ListItem(parser.getBloodGroup());
            }

            ListItem item40;
            if (parser.getApplicantGender().isEmpty()){
                item40 = new ListItem("NA");
            }else {
                item40 = new ListItem(parser.getApplicantGender());
            }

            ListItem item50;
            if (parser.getTRValidities().isEmpty()) {
                item50 = new ListItem("NA");
            } else {
                String[] splitName = parser.getTRValidities().split("to");
                if (splitName.length >=2){
                    item50 = new ListItem(splitName[1].trim());
                }else{
                    item50 = new ListItem(parser.getTRValidities());
                }
            }

            ListItem item60;
            if (parser.getDLCOVNames().isEmpty()){
                item60 = new ListItem("NA");
            }else {
                item60 = new ListItem(parser.getDLCOVNames());
            }

            list2.add(item10);
            list2.add(item20);
            list2.add(item30);
            list2.add(item40);
            list2.add(item50);
            list2.add(item60);


            //For Title
            List list3 = new List();
            list3.setListSymbol("");

            ListItem item11 = new ListItem("Name : ");
            ListItem item21 = new ListItem("Date of Birth : ");
            ListItem item31 = new ListItem("Father's Name : ");
            ListItem item41 = new ListItem("DL Number : ");
            ListItem item61 = new ListItem("NT Validity : ");

            list3.add(item11);
            list3.add(item21);
            list3.add(item31);
            list3.add(item41);
            list3.add(item61);

            //For Value

            List list4 = new List();
            list4.setListSymbol("");

            ListItem item14;
            if (parser.getDLCOVNames().isEmpty()){
                item14 = new ListItem("NA");
            }else {
                if (Objects.requireNonNull(parser.getApplicantname()).length()>12){
                    String[] splitName = parser.getApplicantname().split(" ");
                    if (splitName.length >=2){
                        int s = splitName[0].length() + splitName[1].length();
                        if (s >12){
                            item14 = new ListItem(splitName[0]);
                        }else{
                            item14 = new ListItem(splitName[0] +" "+ splitName[1]);
                        }
                    }else{
                        item14 = new ListItem(splitName[0]);
                    }
                }else {
                    item14 = new ListItem(parser.getApplicantname());
                }

            }

            ListItem item24;
            if (parser.getApplicantGender().isEmpty()){
                item24 = new ListItem("NA");
            }else {
                item24 = new ListItem(formatdate(parser.getDateofBirth(), "yyyy-MM-dd", "dd-MM-yyyy"));
            }

            ListItem item34;
            if (parser.getApplicantGender().isEmpty()){
                item34 = new ListItem("NA");
            }else {
                item34 = new ListItem(parser.getFatherName());
            }

            ListItem item44;
            if (parser.getApplicantGender().isEmpty()){
                item44 = new ListItem("NA");
            }else {
                item44 = new ListItem(parser.getDlno());
            }

            ListItem item64;
            if (parser.getNTValidities().isEmpty()){
                item64 = new ListItem("NA");
            }else {
                String[] splitName = parser.getNTValidities().split("to");
                if (splitName.length >=2){
                    item64 = new ListItem(splitName[1].trim());
                }else{
                    item64 = new ListItem(parser.getNTValidities());
                }
            }

            list4.add(item14);
            list4.add(item24);
            list4.add(item34);
            list4.add(item44);
            list4.add(item64);

            PdfPCell cell1 = new PdfPCell();
            cell1.addElement(list1);
            cell1.setBorderColor(BaseColor.BLACK);
            cell1.setBorder(border);
            cell1.setPadding(5);
            cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell1.setVerticalAlignment(Element.ALIGN_CENTER);

            PdfPCell cell2 = new PdfPCell();
            cell2.addElement(list2);
            cell2.setBorderColor(BaseColor.BLACK);
            cell2.setBorder(border);
            cell2.setPadding(5);
            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell2.setVerticalAlignment(Element.ALIGN_CENTER);

            PdfPCell cell3 = new PdfPCell();
            cell3.addElement(list3);
            cell3.setBorderColor(BaseColor.BLACK);
            cell3.setBorder(border);
            cell3.setPadding(5);
            cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell3.setVerticalAlignment(Element.ALIGN_CENTER);

            PdfPCell cell4 = new PdfPCell();
            cell4.addElement(list4);
            cell4.setBorderColor(BaseColor.BLACK);
            cell4.setBorder(border);
            cell4.setPadding(5);
            cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell4.setVerticalAlignment(Element.ALIGN_CENTER);

            table.addCell(cell1);
            table.addCell(cell2);
            table.addCell(cell3);
            table.addCell(cell4);

            PdfPCell cell_outer = new PdfPCell(table);
            cell_outer.setBorderColor(BaseColor.BLACK);
            cell_outer.setBorder(Rectangle.BOX);
            cell_outer.setPadding(5);
            cell_outer.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell_outer.setVerticalAlignment(Element.ALIGN_CENTER);

            table_outer.addCell(cell_outer);


            return table_outer;
        } catch (DocumentException dE) {
            dE.printStackTrace();
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public static PdfPTable createPDFTableInner_two(String title1, String title2, String title3, String title4, Font font, boolean borderStatus) {
        try {

            PdfPTable table_outer = new PdfPTable(1); // 4 columns.
            table_outer.setWidthPercentage(100); //Width 100%
            table_outer.setSpacingBefore(1f); //Space before table
            table_outer.setSpacingAfter(1f); //Space after table

            PdfPTable table = new PdfPTable(2); // 4 columns.
            table.setWidthPercentage(100); //Width 100%
            table.setSpacingBefore(1f); //Space before table
            table.setSpacingAfter(1f); //Space after table

            // Border
            int border = Rectangle.NO_BORDER;
            if (borderStatus) {
                border = Rectangle.BOX;
            }
            //Set Column widths
            float[] columnWidths = {1f, 1f};
            table.setWidths(columnWidths);


            PdfPCell cell1 = new PdfPCell(new Paragraph("Services Requested", font));
            cell1.setBorderColor(BaseColor.BLACK);
            cell1.setBorder(border);
            cell1.setPadding(2);
            cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell1.setVerticalAlignment(Element.ALIGN_CENTER);

            PdfPCell cell2 = new PdfPCell(new Paragraph("Documnetary Proof Required", font));
            cell2.setBorderColor(BaseColor.BLACK);
            cell2.setBorder(border);
            cell2.setPadding(2);
            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell2.setVerticalAlignment(Element.ALIGN_CENTER);


            table.addCell(cell1);
            table.addCell(cell2);


            PdfPCell cell_outer = new PdfPCell(table);
            cell_outer.setBorderColor(BaseColor.BLACK);
            cell_outer.setBorder(Rectangle.BOX);
            cell_outer.setPadding(2);
            cell_outer.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell_outer.setVerticalAlignment(Element.ALIGN_CENTER);

            table_outer.addCell(cell_outer);


            return table_outer;
        } catch (DocumentException dE) {
            dE.printStackTrace();
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public static PdfPTable createPDFTableInner_two_list(ResultItemSubmit parser, String title1, String title2, String title3, String title4, Font font, boolean borderStatus) {
        try {

            PdfPTable table_outer = new PdfPTable(1); // 4 columns.
            table_outer.setWidthPercentage(100); //Width 100%

            PdfPTable table = new PdfPTable(2); // 4 columns.
            table.setWidthPercentage(100); //Width 100%
            table.setSpacingBefore(1f); //Space before table
            table.setSpacingAfter(1f); //Space after table


            // Border
            int border = Rectangle.NO_BORDER;
            if (borderStatus) {
                border = Rectangle.BOX;
            }
            //Set Column widths
            float[] columnWidths = {1f, 1f};
            table.setWidths(columnWidths);

            List list1 = new List();
            list1.setListSymbol("1. ");

            try {
                if (!parser.getServicesRequested().getJsonMember513().isEmpty()) {
                    ListItem item1 = new ListItem("Issue of Duplicate DL");
                    list1.add(item1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                if (!parser.getServicesRequested().getJsonMember514().isEmpty()) {
                    ListItem item1 = new ListItem("Renewal of DL");
                    list1.add(item1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                if (!parser.getServicesRequested().getJsonMember515().isEmpty()) {
                    ListItem item1 = new ListItem("Change of Address in DL");
                    list1.add(item1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                if (!parser.getServicesRequested().getJsonMember516().isEmpty()) {
                    ListItem item1 = new ListItem("Replacement of DL");
                    list1.add(item1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                if (!parser.getServicesRequested().getJsonMember523().isEmpty()) {
                    ListItem item1 = new ListItem("DL Extract");
                    list1.add(item1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                if (!parser.getServicesRequested().getJsonMember525().isEmpty()) {
                    ListItem item1 = new ListItem("International Driving Permit");
                    list1.add(item1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                if (!parser.getServicesRequested().getJsonMember537().isEmpty()) {
                    ListItem item1 = new ListItem("RE-VALIDATION OF EXPIRED DL");
                    list1.add(item1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                if (!parser.getServicesRequested().getJsonMember548().isEmpty()) {
                    ListItem item1 = new ListItem("Change of Date of Birth in DL");
                    list1.add(item1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                if (!parser.getServicesRequested().getJsonMember524().isEmpty()) {
                    ListItem item1 = new ListItem("Endorsement to Drive in Hill Region");
                    list1.add(item1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                if (!parser.getServicesRequested().getJsonMember526().isEmpty()) {
                    ListItem item1 = new ListItem("Change of Name in DL");
                    list1.add(item1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }


            //For Value

            List list2 = new List();
            list2.setListSymbol("");


            ListItem item10 = new ListItem(parser.getDocumentaryProofsRequired());
            // ListItem item20 = new ListItem("Photocopy of Driving Licence");
            // ListItem item30 = new ListItem("Medical Certificate - Form 1A ");
            ListItem item301 = new ListItem("   ");

            list2.add(item10);
            //  list2.add(item20);
            //   list2.add(item30);
            list2.add(item301);

            PdfPCell cell1 = new PdfPCell();
            cell1.addElement(list1);
            cell1.setBorderColor(BaseColor.BLACK);
            cell1.setBorder(border);
            cell1.setPadding(5);
            cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell1.setVerticalAlignment(Element.ALIGN_CENTER);

            PdfPCell cell2 = new PdfPCell();
            cell2.addElement(list2);
            cell2.setBorderColor(BaseColor.BLACK);
            cell2.setBorder(border);
            cell2.setPadding(8);
            cell2.setColspan(3);
            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell2.setVerticalAlignment(Element.ALIGN_CENTER);


            table.addCell(cell1);
            table.addCell(cell2);


            PdfPCell cell_outer = new PdfPCell(table);
            cell_outer.setBorderColor(BaseColor.BLACK);
            cell_outer.setBorder(Rectangle.NO_BORDER);
            cell_outer.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell_outer.setVerticalAlignment(Element.ALIGN_CENTER);

            table_outer.addCell(cell_outer);


            return table_outer;
        } catch (DocumentException dE) {
            dE.printStackTrace();
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public static PdfPTable createPDFTableInner_one_list(ResultItemSubmit parser, String title1, String title2, String title3, String title4, Font font, boolean borderStatus) {
        try {

            PdfPTable table_outer = new PdfPTable(1); // 4 columns.
            table_outer.setWidthPercentage(100); //Width 100%

            PdfPTable table = new PdfPTable(1); // 4 columns.
            table.setWidthPercentage(100); //Width 100%
            table.setSpacingBefore(1f); //Space before table
            table.setSpacingAfter(1f); //Space after table


            // Border
            int border = Rectangle.NO_BORDER;
            if (borderStatus) {
                border = Rectangle.BOX;
            }
            //Set Column widths
            float[] columnWidths = {1f};
            table.setWidths(columnWidths);


            //For Value

            List list2 = new List();
            list2.setListSymbol("*");


            ListItem item10 = new ListItem("Your Application for Services on Driving Licence is accepted for Processing. For all future references quote this Application Number : " + parser.getApplicationNo());
            ListItem item20 = new ListItem(parser.getSmsConfirmation());
            ListItem item30 = new ListItem("Applicant should take print out of the Application Form (pre filled) and duly signed with all required Documents to be concerned RTO office");
            ListItem item301 = new ListItem("The online facility of application submission, upload documents, payment of fees, slot booking etc., does not complete the process of issue of Driving Licence or any other Service requested. The applicant has to compulsorily visit the concerned Road Transport Office to finish the process of issue of Driving Licence and/or any other associated services.   ");
            ListItem item302 = new ListItem("Applicants are requested to note that after completion of all stages mentioned under `Applicant Stages’, the applicant has to visit the concerned Road Transport Office on the scheduled date of appointment, along with the necessary documents to complete the remaining process (or) In cases where online slot booking facility is not available for any particular RTO, the applicant has to go to the concerned Road Transport Office at the earliest along with the necessary documents, to complete the remaining process.  ");

            list2.add(item10);
            list2.add(item20);
            list2.add(item30);
            list2.add(item301);
            list2.add(item302);


            PdfPCell cell2 = new PdfPCell();
            cell2.addElement(list2);
            cell2.setBorderColor(BaseColor.BLACK);
            cell2.setBorder(border);
            cell2.setPadding(8);
            cell2.setColspan(3);
            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell2.setVerticalAlignment(Element.ALIGN_CENTER);

            table.addCell(cell2);


            PdfPCell cell_outer = new PdfPCell(table);
            cell_outer.setBorderColor(BaseColor.BLACK);
            cell_outer.setBorder(Rectangle.NO_BORDER);
            cell_outer.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell_outer.setVerticalAlignment(Element.ALIGN_CENTER);

            table_outer.addCell(cell_outer);


            return table_outer;
        } catch (DocumentException dE) {
            dE.printStackTrace();
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public static PdfPTable createPDFTableInner_address(ResultItemSubmit parser, String title1, String title2, String title3, String title4, Font font, boolean borderStatus) {
        try {
            PdfPTable table = new PdfPTable(2); // 4 columns.
            table.setWidthPercentage(100); //Width 100%
            table.setSpacingBefore(1f); //Space before table
            table.setSpacingAfter(1f); //Space after table

            // Border
            int border = Rectangle.NO_BORDER;
            if (borderStatus) {
                border = Rectangle.BOX;
            }
            //Set Column widths
            float[] columnWidths = {1f, 1f};
            table.setWidths(columnWidths);


            PdfPCell cell1 = new PdfPCell(new Paragraph(parser.getApplicantAddress(), font));
            cell1.setBorderColor(BaseColor.BLACK);
            cell1.setBorder(border);
            cell1.setPadding(5);
            cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell1.setVerticalAlignment(Element.ALIGN_CENTER);

            PdfPCell cell2 = new PdfPCell(new Paragraph(parser.getRtoLocation(), font));
            cell2.setBorderColor(BaseColor.BLACK);
            cell2.setBorder(border);
            cell2.setPadding(5);
            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell2.setVerticalAlignment(Element.ALIGN_CENTER);

            table.addCell(cell1);
            table.addCell(cell2);
            return table;
        } catch (DocumentException dE) {
            dE.printStackTrace();
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
