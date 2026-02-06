package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * <p>[概 要] 連絡・配信機能受渡パラメータの XML を作成するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2010/12/17 v4-02 対応</p>
 * <p>Copyright(c) 2007, 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2010/12/17 宋   正訓 対応
 */
final class PowerfailMonitorXMLCreator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorXMLCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    //v4-02 修正開始
    /**
     * xml エンコードです。
     */
    //private static final String ENCODE_XML = "SJIS";
    private static final String ENCODE_XML = "Windows-31J";
    //v4-02 修正終了

    /**
     * imode 要素文字列です。
     */
    private static final String ELEMENT_IMODE = "imode";

    /**
     * data_area 要素文字列です。
     */
    private static final String ELEMENT_DATA_AREA = "data_area";

    /**
     * data_keniki 要素文字列です。
     */
    private static final String ELEMENT_DATA_KENIKI = "data_keniki";

    /**
     * data_svcenter 要素文字列です。
     */
    private static final String ELEMENT_DATA_SVCENTER = "data_svcenter";

    /**
     * data_bil 要素文字列です。
     */
    private static final String ELEMENT_DATA_BIL = "data_bil";

    /**
     * data_bill 要素文字列です。
     */
    private static final String ELEMENT_DATA_BILL = "data_bill";

    /**
     * data_billshisan 要素文字列です。
     */
    private static final String ELEMENT_DATA_BILLSHISAN = "data_billshisan";

    /**
     * data_eng 要素文字列です。
     */
    private static final String ELEMENT_DATA_ENG = "data_eng";

    /**
     * data_keiho 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEIHO = "data_keiho";

    /**
     * data_keihosyubetsu 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEIHOSYUBETSU = "data_keihosyubetsu";

    /**
     * data_gendate 要素文字列です。
     */
    private static final String ELEMENT_DATA_GENDATE = "data_gendate";

    /**
     * data_recvdate 要素文字列です。
     */
    private static final String ELEMENT_DATA_RECVDATE = "data_recvdate";

    /**
     * data_keika 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEIKA = "data_keika";

    /**
     * data_tenso 要素文字列です。
     */
    private static final String ELEMENT_DATA_TENSO = "data_tenso";

    /**
     * data_sitencd 要素文字列です。
     */
    private static final String ELEMENT_DATA_SITENCD = "data_sitencd";

    /**
     * data_eigyocd 要素文字列です。
     */
    private static final String ELEMENT_DATA_EIGYOCD = "data_eigyocd";

    /**
     * data_sccd 要素文字列です。
     */
    private static final String ELEMENT_DATA_SCCD = "data_sccd";

    /**
     * 県域支店名称の文字列長です。
     */
    private static final int LEN_EIGYO_NM = 10;

    /**
     * サービスセンタ名称の文字列長です。
     */
    private static final int LEN_SC_NM = 20;

    /**
     * ビルランク名称の文字列長です。
     */
    private static final int LEN_BLRANK = 2;

    /**
     * ビル名称の文字列長です。
     */
    private static final int LEN_BILL_NM = 24;

    /**
     * 監視資産管理会社名称の文字列長です。
     */
    private static final int LEN_SISNKAI_NM = 40;

    /**
     * ブロック支店ＣＤのコード長です。
     */
    private static final int LEN_SITEN_CD = 2;

    /**
     * 県域支店ＣＤのコード長です。
     */
    private static final int LEN_EIGYO_CD = 3;

    /**
     * サービスセンタＣＤのコード長です。
     */
    private static final int LEN_SC_CD = 3;

    /**
     * 警報種別名称（停電）です。
     */
    private static final String KEIHOUSBT_NM = "停電";

    /**
     * 空文字を表します。
     */
    private static final String EMPTY = "";

    /**
     * 「有り」文字列です。
     */
    private static final String ARI = "有り";

    /**
     * 「無し」文字列です。
     */
    private static final String NASI = "無し";

    /**
     * 「共有」文字列です。
     */
    private static final String KYOYU = "(共有)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private PowerfailMonitorXMLCreator() {
    }

    /**
     * <p>[概 要] 連絡・配信機能受渡パラメータのi-mode出力用帳票出力イメージXMLを作成します。</p>
     * <p>[詳 細] i-mode出力用帳票出力イメージXML
     * <pre>
     * root
     *  ┗imode
     *      ┣data_area
     *      ┃ ┣data_keniki
     *      ┃ ┗data_svcenter
     *      ┣data_bil
     *      ┃ ┣data_bill
     *      ┃ ┣data_billshisan
     *      ┃ ┗data_eng
     *      ┣data_keiho
     *      ┃ ┣data_keihosyubetsu
     *      ┃ ┣data_gendate
     *      ┃ ┣data_recvdate
     *      ┃ ┗data_keika
     *      ┗data_tenso
     *         ┣data_sitencd
     *         ┣data_eigyocd
     *         ┗data_sccd
     * </pre>
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @param param XML作成メソッドパラメータ
     * @return 連絡・配信機能の帳票用 XML
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws TransformerException 変換例外の場合
     */
    static String createXML(PowerfailMonitorXMLCreatorParameters param)
        throws ParserConfigurationException, TransformerException {

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();

        Document plainDocument = documentBuilder.newDocument();

        // <imode> 要素を作成
        Element elementImode = plainDocument.createElement(ELEMENT_IMODE);

        // <data_area> 要素を作成
        Element elementDataArea = plainDocument.createElement(ELEMENT_DATA_AREA);

        // <imode> 要素に <data_area> 要素を追加
        elementImode.appendChild(elementDataArea);

        // 県域
        // <data_keniki> 要素を作成
        Element elementDataKeniki = plainDocument.createElement(ELEMENT_DATA_KENIKI);

        // <data_keniki> 要素にテキストノードを追加
        elementDataKeniki.appendChild(plainDocument.createTextNode(
                TextHelper.nullToQuestion(param.getEigyoNm(), LEN_EIGYO_NM)));

        // <data_area> 要素に <data_keniki> 要素を追加
        elementDataArea.appendChild(elementDataKeniki);

        // サービスセンタ
        // <data_svcenter> 要素を作成
        Element elementDataSvCenter = plainDocument.createElement(ELEMENT_DATA_SVCENTER);

        // <data_svcenter> 要素にテキストノードを追加
        elementDataSvCenter.appendChild(plainDocument.createTextNode(
                TextHelper.nullToQuestion(param.getScNm(), LEN_SC_NM)));

        // <data_area> 要素に <data_svcenter> 要素を追加
        elementDataArea.appendChild(elementDataSvCenter);

        // <data_bil> 要素を作成
        Element elementDataBil = plainDocument.createElement(ELEMENT_DATA_BIL);

        // <imode> 要素に <data_bil> 要素を追加
        elementImode.appendChild(elementDataBil);

        // ビルランク＋ビル名称
        // <data_bill> 要素を作成
        Element elementDataBill = plainDocument.createElement(ELEMENT_DATA_BILL);

        // <data_bill> 要素にテキストノードを追加
        elementDataBill.appendChild(plainDocument.createTextNode(
                TextHelper.nullToQuestion(param.getBlRank(), LEN_BLRANK)
                + TextHelper.nullToQuestion(param.getBillNm(), LEN_BILL_NM)));

        // <data_bil> 要素に <data_bill> 要素を追加
        elementDataBil.appendChild(elementDataBill);

        // ビル資産管理会社
        // <data_billshisan> 要素を作成
        Element elementDataBillShisan = plainDocument.createElement(ELEMENT_DATA_BILLSHISAN);

        // <data_billshisan> 要素にテキストノードを追加
        elementDataBillShisan.appendChild(plainDocument.createTextNode(
                TextHelper.nullToQuestion(param.getSisnkaiNm(), LEN_SISNKAI_NM)));

        // <data_bil> 要素に <data_billshisan> 要素を追加
        elementDataBil.appendChild(elementDataBillShisan);

        // エンジン有無
        // <data_eng> 要素を作成
        Element elementDataEng = plainDocument.createElement(ELEMENT_DATA_ENG);

        // <data_eng> 要素にテキストノードを追加
        elementDataEng.appendChild(plainDocument.createTextNode(
                getEngineUmNm(param.getEngFlag())));

        // <data_bil> 要素に <data_eng> 要素を追加
        elementDataBil.appendChild(elementDataEng);

        // <data_keiho> 要素を作成
        Element elementDataKeiho = plainDocument.createElement(ELEMENT_DATA_KEIHO);

        // <imode> 要素に <data_keiho> 要素を追加
        elementImode.appendChild(elementDataKeiho);

        // 警報種別
        // <data_keihosyubetsu> 要素を作成
        Element elementDataKeihosyubetsu =
            plainDocument.createElement(ELEMENT_DATA_KEIHOSYUBETSU);

        // <data_keihosyubetsu> 要素にテキストノードを追加
        elementDataKeihosyubetsu.appendChild(plainDocument.createTextNode(
                KEIHOUSBT_NM));

        // <data_keiho> 要素に <data_keihosyubetsu> 要素を追加
        elementDataKeiho.appendChild(elementDataKeihosyubetsu);

        // 発生日時
        // <data_gendate> 要素を作成
        Element elementDataGendate =
            plainDocument.createElement(ELEMENT_DATA_GENDATE);

        // <data_gendate> 要素にテキストノードを追加
        elementDataGendate.appendChild(plainDocument.createTextNode(
                getDateString(param.getAlarmGenDt(), param.getGenKeihoDtSbt())));

        // <data_keiho> 要素に <data_gendate> 要素を追加
        elementDataKeiho.appendChild(elementDataGendate);

        // 復旧日時
        // <data_recvdate> 要素を作成
        Element elementDataRecvdate =
            plainDocument.createElement(ELEMENT_DATA_RECVDATE);

        // <data_recvdate> 要素にテキストノードを追加
        elementDataRecvdate.appendChild(plainDocument.createTextNode(
                getDateString(param.getAlarmRestDt(), param.getRestKeihoDtSbt())));

        // <data_keiho> 要素に <data_recvdate> 要素を追加
        elementDataKeiho.appendChild(elementDataRecvdate);

        // 経過時間
        // <data_keika> 要素を作成
        Element elementDataKeika =
            plainDocument.createElement(ELEMENT_DATA_KEIKA);

        // <data_keika> 要素にテキストノードを追加
        elementDataKeika.appendChild(plainDocument.createTextNode(
                getKeikaTime(param.getKeikaTime(), param.getKeikaTimeSbt())));

        // <data_keiho> 要素に <data_keika> 要素を追加
        elementDataKeiho.appendChild(elementDataKeika);

        // <data_tenso> 要素を作成
        Element elementDataTenso = plainDocument.createElement(ELEMENT_DATA_TENSO);

        // <imode> 要素に <data_tenso> 要素を追加
        elementImode.appendChild(elementDataTenso);

        // ブロック支店ＣＤ
        // <data_sitencd> 要素を作成
        Element elementDataSitenCd =
            plainDocument.createElement(ELEMENT_DATA_SITENCD);

        // <data_sitencd> 要素にテキストノードを追加
        elementDataSitenCd.appendChild(plainDocument.createTextNode(
                paddingZero(param.getSitenCd(), LEN_SITEN_CD)));

        // <data_tenso> 要素に <data_sitencd> 要素を追加
        elementDataTenso.appendChild(elementDataSitenCd);

        // 県域支店ＣＤ
        // <data_eigyocd> 要素を作成
        Element elementDataEigyoCd =
            plainDocument.createElement(ELEMENT_DATA_EIGYOCD);

        // <data_eigyocd> 要素にテキストノードを追加
        elementDataEigyoCd.appendChild(plainDocument.createTextNode(
                paddingZero(param.getEigyoCd(), LEN_EIGYO_CD)));

        // <data_tenso> 要素に <data_eigyocd> 要素を追加
        elementDataTenso.appendChild(elementDataEigyoCd);

        // サービスセンタＣＤ
        // <data_sccd> 要素を作成
        Element elementDataScCd =
            plainDocument.createElement(ELEMENT_DATA_SCCD);

        // <data_sccd> 要素にテキストノードを追加
        elementDataScCd.appendChild(plainDocument.createTextNode(
                paddingZero(param.getScCd(), LEN_SC_CD)));

        // <data_tenso> 要素に <data_sccd> 要素を追加
        elementDataTenso.appendChild(elementDataScCd);

        try {

            TransformerFactory tfactory = TransformerFactory.newInstance();
            Transformer transformer = tfactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, ENCODE_XML);
            transformer.transform(new DOMSource(elementImode),
                new StreamResult(out));

            return out.toString();
        } finally {
            if (out != null) {
                try {
                    out.close();
                } catch (IOException e) {
                    // 対応する必要はありません
                }
            }
        }
    }

    /**
     * <p>[概 要] 警報発生日時を表示用に編集した文字列を返します。</p>
     * <p>[詳 細] 警報発生日時の表示用文字列を取得する場合に呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date 日付
     * @param keihoDtSbt 警報日時識別フラグ
     * @return 表示用に編集した日付文字列(MM/dd HH:mm:ssの形式または(MM/dd HH:mm:ss))
     */
    private static String getDateString(Date date, int keihoDtSbt) {

        if (date == null) {
            return EMPTY;
        }

        // 画面表示用日付設定
        StringBuffer sb = new StringBuffer(PowerfailMonitorFormatUtil.formatDayTime(date));

        // 警報日時識別(発生)の判定
        if (keihoDtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
            // 初期情報の場合
            // ()で括る
            sb.insert(0, "(").append(")");
        } else {
            // 変化情報の場合
            // 位置合わせのためスペースを付加する
            sb.insert(0, " ");
        }
        return sb.toString();
    }

    /**
     * <p>[概 要] 経過時間を表示用に編集した文字列を返します。</p>
     * <p>[詳 細] 警報発生日時の表示用文字列を取得する場合に呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keikaTime 経過時間
     * @param keikaDtSbt 警報日時識別フラグ
     * @return 表示用に編集した日付文字列(ZZZ9:99の形式または(ZZZ9:99))
     */
    private static String getKeikaTime(String keikaTime, int keikaDtSbt) {

        if (keikaTime == null) {
            return EMPTY;
        }

        // 画面表示用日付設定
        StringBuffer sb = new StringBuffer(keikaTime);

        // 警報日時識別(発生)の判定
        if (keikaDtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
            // 初期情報の場合
            // ()で括る
            sb.insert(0, "(").append(")");
        } else {
            // 変化情報の場合
            // 位置合わせのためスペースを付加する
            sb.insert(0, " ");
        }
        return sb.toString();
    }

    /**
     * <p>[概 要] エンジン有無文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param engFlag エンジン有無フラグ
     * @return エンジン有無文字列
     */
    private static String getEngineUmNm(int engFlag) {

        if (engFlag == NullValueConstants.INT_NULL) {
            return EMPTY;
        }

        StringBuffer sb = new StringBuffer();
        sb.append("ENG");

        switch(engFlag) {

        // エンジン無
        case EngineFlgConstants.NONE:
            sb.append(NASI);
            break;
        // エンジン有
        case EngineFlgConstants.EXIST:
            sb.append(ARI);
            break;
        // エンジン有(共有)
        case EngineFlgConstants.EXIST_COMMON:
            sb.append(ARI);
            sb.append(KYOYU);
            break;
        // エンジン無(共有)
        case EngineFlgConstants.NONE_COMMON:
            sb.append(NASI);
            sb.append(KYOYU);
            break;
        // 上記以外の場合は、空文字を返却
        default:
            return EMPTY;
        }

        return sb.toString();
    }

    /**
     * <p>[概 要] 指定桁数を０埋めします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 値
     * @param digit 桁数
     * @return ０埋めされた文字列
     */
    private static String paddingZero(int val, int digit) {

        String str = String.valueOf(val);
        int length = digit - str.length();
        if (digit <= 0) {
            return str;
        }

        char[] ch = new char[digit];
        Arrays.fill(ch, '0');
        System.arraycopy(str.toCharArray(), 0, ch, length, str.length());

        return new String(ch);
    }
}

/*
 * $Log: PowerfailMonitorXMLCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
