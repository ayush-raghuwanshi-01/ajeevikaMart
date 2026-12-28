/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mapit.sup.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

import org.xhtmlrenderer.pdf.ITextFontResolver;
import org.xhtmlrenderer.pdf.ITextRenderer;

import com.itextpdf.text.pdf.BaseFont;

/**
 *
 * @author kunal
 */
public class StringToPdfConvertor {

    public static void create(OutputStream outputStream, String html) {
        ITextRenderer renderer = new ITextRenderer();
        try {
// we need to create the target PDF 
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(outputStream, false);
        } catch (Exception ex) {
        } finally {
            renderer.finishPDF();
        }
    }

    public static void createKrutiDev(OutputStream outputStream, String html, String fontPath) {
        ITextRenderer renderer = new ITextRenderer();
        try {
            ITextFontResolver resolver = renderer.getFontResolver();
            resolver.addFont(fontPath, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(outputStream, false);
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            renderer.finishPDF();
        }
    }

//    public static void main(String[] args) throws Exception {
//        try {
//            OutputStream stream = new FileOutputStream(new File("d://vikas.pdf"));
//        String slash = "<span class=\"english-data\">/</span>";
//        String or = "<span class=\"english-data\">|</span>";
//        String html = "<html>\n"
//                + "<head>\n"
//                + "<meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\"/>\n"
//                + "<style type=\"text/css\">\n"
//                + "            \n"               
//                + "			.hindi-heading{\n"
//                + "				font-family: \"Kruti Dev 010\";\n"
//                + "				font-size: 20px;\n"
//                + "				font-weight:bold;\n"
//                + "				font-style:normal;\n"
//                + "				}\n"
//                + "			.hindi-data{\n"
//                + "				font-family: \"Kruti Dev 010\";\n"
//                + "				font-size: 20px;\n"
//                + "				}\n"
//                + "			body{\n"
//                + "				font-family: arial, sans-serif;font-size: 16px;\n"
//                + "				font-style:normal;\n"
//                + "				} \n"
//                + "            table.detail-tbl{\n"
//                + "                border-collapse: collapse;      \n"
//                + "            }\n"
//                + "            table.detail-tbl td.cn{\n"
//                + "                text-align: center;\n"
//                + "            }\n"
//                + "            table.detail-tbl th{\n"
//                + "                text-align: center;\n"
//                + "            }\n"
//                + "            table.detail-tbl th.rotate {\n"
//                + "                /* FF3.5+ */\n"
//                + "                -moz-transform: rotate(-90.0deg);\n"
//                + "                /* Opera 10.5 */\n"
//                + "                -o-transform: rotate(-90.0deg);\n"
//                + "                /* Saf3.1+, Chrome */\n"
//                + "                -webkit-transform: rotate(-90.0deg);\n"
//                + "                /* IE6,IE7 */\n"
//                + "                filter: progid: DXImageTransform.Microsoft.BasicImage(rotation=0.083);\n"
//                + "                /* IE8 */\n"
//                + "                -ms-filter: \"progid:DXImageTransform.Microsoft.BasicImage(rotation=0.083)\";\n"
//                + "                /* Standard */\n"
//                + "                transform: rotate(-90.0deg);            }\n"
//                + "            @media print\n"
//                + "            {\n"
//                + "                table { page-break-after:auto }\n"
//                + "                tr    { page-break-inside:avoid; page-break-after:auto }\n"
//                + "                td    { page-break-inside:avoid; page-break-after:auto }\n"
//                + "                div    { page-break-inside:avoid; page-break-after:auto }\n"
//                + "                thead { display:table-header-group }\n"
//                + "                tfoot { display:table-footer-group }\n"
//                + "                body{padding: 0px; margin: 0px; } \n"
//                + "            }\n"
//                + "            table.detail-tbl tr td table.inner-tbl{\n"
//                + "                border-collapse: collapse;                  \n"
//                + "            }  \n"
//                + "            table.detail-tbl tr td.small{\n"
//                + "            }\n"
//                + "            table.detail-tbl tr td table.inner-tbl th,table.detail-tbl tr td table.inner-tbl td,table.inner-tbl td,table.inner-tbl th{\n"
//                + "                padding: 5px;\n"
//                + "                border: 1px solid black;\n"
//                + "            }\n"
//                + "            table.inner-tbl h1.title{\n"
//                + "                padding: 0px; margin: 0px;\n"
//                + "            }\n"
//                + "			.left{\n"
//                + "				text-align:left;\n"
//                + "			}\n"
//                + "			.right{\n"
//                + "				text-align:right;\n"
//                + "			}\n"
//                + "			.my-center{\n"
//                + "				text-align: center;\n"
//                + "			}\n"
//                + "			.estAmount td { padding: 5px; }\n"
//                + "			.bg-image-tbl { \n"
////                + "				background: url(\"https://sankalp.mpcz.in/NSC/resources/img/watermark_mpmkvvcl.png\");\n"
//                + "				background-repeat:no-repeat;\n"
//                + "    			background-position:center center;	\n"
//                + "				}\n"
//                + "					\n"
//                + "				\n"
//                + "        </style>\n"
//                + "</head>\n"
//                + "<body>\n"
//                + "<table width=\"100%\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" class=\"detail-tbl\">\n"
//                + "  <tr>\n"
//                + "    <td><img src=\"http://sankalp.mpcz.in/NSC/resources/img/krishi_sankalp_header_hindi.jpg\" width=\"100%\"/></td>\n"
//                + "  </tr>\n"
//                + "  <tr>\n"
//                + "  \n"
//                + "  <td>\n"
//                + "  \n"
//                + "  <table class=\"bg-image-tbl\" >\n"
//                + "    <tr>\n"
//                + "      <td>\n"
//                + "    <tr>\n"
//                + "      <td><hr style=\"color: black;\"/></td>\n"
//                + "    </tr>\n"
//                + "    <tr>\n"
//                + "      <td><table width=\"100%\" >\n"
//                + "          <tr>\n"
//                + "            <td width=\"20%\"><span class=\"hindi-heading\">buo‚bl uacj</span></td>\n"
//                + "            <td width=\"30%\"><strong>:</strong> 18004512</td>\n"
//                + "            <td width=\"40%\" style=\"text-align:right;\"><span class=\"hindi-heading\">nLrkost Ø-</span> :  1805622389520</td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td width=\"20%\"><span class=\"hindi-heading\">fo\"k; </span></td>\n"
//                + "            <td width=\"30%\"><strong>:</strong> 18004512</td>\n"
//                + "            <td width=\"40%\"></td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td width=\"20%\"><span class=\"hindi-heading\">fnukad </span></td>\n"
//                + "            <td width=\"30%\"><strong>:</strong> 18004512</td>\n"
//                + "            <td width=\"40%\"></td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td width=\"20%\"><span class=\"hindi-heading\">Hkqxrku fLFkfr </span></td>\n"
//                + "            <td width=\"30%\"><strong>:</strong> 18004512</td>\n"
//                + "            <td width=\"40%\"></td>\n"
//                + "          </tr>\n"
//                + "        </table></td>\n"
//                + "    </tr>\n"
//                + "    <tr>\n"
//                + "      <td><hr style=\"color: black;\"/></td>\n"
//                + "    </tr>\n"
//                + "    <tr>\n"
//                + "      <td><table width=\"100%\" border=\"0\">\n"
//                + "          <tr>\n"
//                + "            <td colspan=\"2\" width=\"100%\"><span class=\"hindi-heading\"><strong><u>vkosnu fooj.k </u></strong></span></td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td width=\"5%\"><span class=\"hindi-heading\">'kSysUæ </span></td>\n"
//                + "            <td width=\"30%\"><strong>:</strong> 18004512</td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td width=\"5%\"><span class=\"hindi-heading\">vkosnd dk uke </span></td>\n"
//                + "            <td width=\"30%\"><strong>:</strong> 18004512</td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td width=\"5%\"><span class=\"hindi-heading\">çkdDyu dh jkf'k </span></td>\n"
//                + "            <td width=\"30%\"><strong>:</strong> 18004512</td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td width=\"5%\"><span class=\"hindi-heading\">eksckby uacj </span></td>\n"
//                + "            <td width=\"30%\"><strong>:</strong> 18004512</td>\n"
//                + "          </tr>\n"
//                + "        </table></td>\n"
//                + "    </tr>\n"
//                + "    <tr>\n"
//                + "      <td><table width=\"100%\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" class=\"detail-tbl\">\n"
//                + "          <tr width=\"100%\">\n"
//                + "            <td colspan=\"3\"><hr style=\"color: black;\"/></td>\n"
//                + "          </tr>\n"
//                + "        </table></td>\n"
//                + "    </tr>\n"
//                + "    <tr>\n"
//                + "      <td width=\"100%\"><span class=\"hindi-heading\"><strong><u>çHkkj fooj.k</u></strong></span><br/>\n"
//                + "        <br/></td>\n"
//                + "    </tr>\n"
//                + "    <tr>\n"
//                + "      <td><table width=\"100%\" align=\"left\" class=\"estAmount\" style=\"border:#000000 0px solid; border-collapse:collapse;\"  border=\"1\">\n"
//                + "          <tr>\n"
//                + "            <td class=\"my-center\"><span class=\"hindi-heading\"><strong>Øekad </strong></span></td>\n"
//                + "            <td class=\"my-center\"><span class=\"hindi-heading\"><strong>çHkkj </strong></span></td>\n"
//                + "            <td class=\"my-center\"><span class=\"hindi-heading\"><strong>[kkrk dksM </strong></span></td>\n"
//                + "            <td class=\"my-center\"><span class=\"hindi-heading\"><strong>jkf'k </strong></span></td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td class=\"my-center\">1</td>\n"
//                + "            <td class=\"left\"><span class=\"hindi-heading\">vkosnu Q‚eZ 'kqYd </span></td>\n"
//                + "            <td class=\"right\">62.369</td>\n"
//                + "            <td class=\"right\">1800</td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td class=\"left\" colspan=\"3\"><span class=\"hindi-heading\">dqy jkf'k </span></td>\n"
//                + "            <td class=\"right\">1800</td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td class=\"left\" colspan=\"4\"><span class=\"hindi-heading\">jkf'k 'kCnksa esa </span></td>\n"
//                + "          </tr>\n"
//                + "        </table></td>\n"
//                + "    </tr>\n"
//                + "    <tr>\n"
//                + "      <td width=\"100%\"><br/>\n"
//                + "        <br/>\n"
//                + "        <br/>\n"
//                + "        <span class=\"hindi-heading\"><strong><u>funsZ'k</u></strong></span><br/>\n"
//                + "        <br/>\n"
//                + "      </td>\n"
//                + "    </tr>\n"
//                + "    <tr>\n"
//                + "      <td><table width=\"100%\" align=\"left\" >\n"
//                + "          <tr>\n"
//                + "            <td class=\"left\">1.</td>\n"
//                + "            <td class=\"left\"><span class=\"hindi-heading\">vkosnd —i;k /;ku nsos dh g\"kZ Hkqxrku ds nkSjku tks buo‚bl uacj vkidks feyk gS ;g buo‚bl uacj flQZ vkSj flQZ blh  buo‚bl ds Hkqxrku ds fy, ekU; gksxk </span> | </td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td class=\"left\">2.</td>\n"
//                + "            <td class=\"left\"><span class=\"hindi-heading\">bl buo‚bl dk mi;ksx —i;k vU; fdlh vkosnu ds Hkqxrku ds fy, u djs </span> | </td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td class=\"left\">3.</td>\n"
//                + "            <td class=\"left\"><span class=\"hindi-heading\">;fn vkius ,u b ,Q Vh </span>( NEFT ) / <span class=\"hindi-heading\">vkj Vh th ,l </span>( RTGS )<span class=\"hindi-heading\"> ds pkyku ek/;e ls Hkqxrku fd;k gS rks ml  pkyku la[;k dk mi;ksx dsoy bl buo‚bl ds fy, djs ] vU; fdlh pkyku dk mi;ksx u djs </span> | </td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td class=\"left\">4.</td>\n"
//                + "            <td class=\"left\"><span class=\"hindi-heading\">fdlh Hkh vkosnu dk Hkqxrku psd </span> ( Cheque ) / <span class=\"hindi-heading\"> Mh Mh </span> ( DD ) <span class=\"hindi-heading\"> ds }kjk ugha fd;k tk ldrk </span> | </td>\n"
//                + "          </tr>\n"
//                + "          <tr>\n"
//                + "            <td class=\"left\">5.</td>\n"
//                + "            <td class=\"left\"><span class=\"hindi-heading\">vkius ;fn v‚uykbu isesaV fd;k gS vkSj vkids [kkrs ls iSls dV pqds gks rks vkSj buo‚bl dk Hkqxrku ugha gqvk gks rks 24 ?kaVs ds varxZr vkidk Hkqxrku gks tk;sxk</span> | </td>\n"
//                + "          </tr>\n"
//                + "        </table></td>\n"
//                + "    </tr>\n"
//                + "    <tr>\n"
//                + "      <td><br/>\n"
//                + "        <br/>\n"
//                + "        <br/>\n"
//                + "        <br/></td>\n"
//                + "    </tr>\n"
//                + "    <tr>\n"
//                + "      <td><hr style=\"color: black;\"/></td>\n"
//                + "    </tr>\n"
//                + "    <tr>\n"
//                + "      <td width=\"100%\"><span style=\"float:left;\">FAX: 2589821, https://sankalp.mpcz.in</span> <span style=\"float:right\"> IP Address : 192.168.168.178 </span> </td>\n"
//                + "    </tr>\n"
//                + "    </td>\n"
//                + "    \n"
//                + "    </tr>\n"
//                + "    \n"
//                + "  </table>\n"
//                + "  </td>\n"
//                + "  \n"
//                + "  </tr>\n"
//                + "  \n"
//                + "</table>\n"
//                + "</body>\n"
//                + "</html>"
//                + " ";
//        html = ReplaceSubstring.replaceInvalidStringFromHtml(html);
//        System.out.println("" + html);
//        String fontPath = "Kruti_Dev_010.ttf";
//        createKrutiDev(stream, html, fontPath);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        
//    }
}
