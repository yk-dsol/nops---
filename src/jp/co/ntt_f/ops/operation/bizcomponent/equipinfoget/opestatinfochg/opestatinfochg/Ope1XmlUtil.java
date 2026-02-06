package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;


/**
 * <p>[概 要] 運転情報1をXMLに変換する際に使用するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/23 CWK2-0089 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/2/24 藤本 薫 CWK2-0089 SI3 JTEST改善
 */
public final class Ope1XmlUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: Ope1XmlUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 全角スペースです。
     */
    private static final String SPACE_ZEN = "　";

    /**
     * 半角スペースです。
     */
    private static final String SPACE_HAN = " ";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private Ope1XmlUtil() {
    }

    /**
     * <p>[概 要] 子要素を生成し、指定の親要素に追加します。</p>
     * <p>[詳 細] 子要素はPositionとColorを属性に持ちます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param doc ドキュメント
     * @param parent 親要素
     * @param childTagName 子要素のタグ名
     * @param childValue 子要素の要素内容
     * @param position 子要素の桁位置
     * @param color 子要素の表示色
     */
    public static void appendChildElement(Document doc, Element parent,
                    String childTagName, String childValue, int position, int color) {
        //子要素を生成
        Element child = doc.createElement(childTagName);
        //子に値をセット
        child.appendChild(doc.createTextNode(childValue));
        //子要素に属性を追加
        Attr attrPosition = doc.createAttribute("Position");
        // CWK2-0089 SI3 修正行
        // attrPosition.setValue(new Integer(position).toString());
        attrPosition.setValue(Integer.toString(position));
        child.setAttributeNode(attrPosition);
        Attr attrColor = doc.createAttribute("Color");
        // CWK2-0089 SI3 修正行
        // attrColor.setValue(new Integer(color).toString());
        attrColor.setValue(Integer.toString(color));
        child.setAttributeNode(attrColor);
        //親要素に子要素を追加
        parent.appendChild(child);
    }

    /**
     * <p>[概 要] 指定された日時を YYYY/M/D　h:mm の形式で返します。</p>
     * <p>[詳 細] 月、日、時については、ゼロサプレスして半角空白に置換します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date 日付書式 YYMMDDHHSS の文字列
     * @return フォーマットした日時
     */
    public static String formatDate(String date) {
        String year = "20" + date.substring(0, 2); // 2000年より前は考慮しない
        // 分以外はゼロサプレス
        String month = date.substring(2, 3).replaceFirst("0", SPACE_HAN)
                        + date.substring(3, 4);
        String day = date.substring(4, 5).replaceFirst("0", SPACE_HAN)
                        + date.substring(5, 6);
        String hour = date.substring(6, 7).replaceFirst("0", SPACE_HAN)
                        + date.substring(7, 8);
        String minute = date.substring(8, 10);
        return year + "/" + month + "/" + day + SPACE_ZEN + hour + ":" + minute;
    }
}

/*
 * $Log: Ope1XmlUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */