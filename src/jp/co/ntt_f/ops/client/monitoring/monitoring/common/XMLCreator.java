package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * <p>[概 要] 連絡・配信機能受渡パラメータの XML を作成するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/12 CWK2-0149 SI4 対応。</p>
 * <p>[履 歴] 2007/01/31 v2_2-15 変更。</p>
 * <p>[履 歴] 2010/12/17 v4-02 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/4/12 橋本 浩一 CWK2-0149 SI4 バグ修正
 * @author 2007/01/31 中嶋善夫 v2_2-15 変更
 * @author 2010/12/17 宋  正訓 v4-02 変更
 */
public final class XMLCreator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XMLCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

    // CWK2-0149 SI4 削除開始
    // /**
    //  * imode_mail 要素文字列です。
    //  */
    // private static final String ELEMENT_IMODE_MAIL = "imode_mail";
    //
    // /**
    //  * anchor_url 要素文字列です。
    //  */
    // private static final String ELEMENT_ANCHOR_URL = "anchor_url";
    // CWK2-0149 SI4 削除終了

    /**
     * output_date 要素文字列です。
     */
    private static final String ELEMENT_OUTPUT_DATE = "output_date";

    /**
     * data_syuturyokunichiij 要素文字列です。
     */
    private static final String ELEMENT_DATA_SYUTURYOKUNICHIIJ = "data_syuturyokunichiij";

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
     * data_sagyo 要素文字列です。
     */
    private static final String ELEMENT_DATA_SAGYO = "data_sagyo";

    /**
     * data_mflg 要素文字列です。
     */
    private static final String ELEMENT_DATA_MFLG = "data_mflg";

    /**
     * data_rest 要素文字列です。
     */
    private static final String ELEMENT_DATA_REST = "data_rest";

    /**
     * data_floor 要素文字列です。
     */
    private static final String ELEMENT_DATA_FLOOR = "data_floor";

    /**
     * data_setubijyoho 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIJYOHO = "data_setubijyoho";

    /**
     * data_setubikyoyuu 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIKYOYUU = "data_setubikyoyuu";

    /**
     * data_setubikobetsu 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIKOBETSU = "data_setubikobetsu";

    /**
     * data_gouki 要素文字列です。
     */
    private static final String ELEMENT_DATA_GOUKI = "data_gouki";

    /**
     * data_unit 要素文字列です。
     */
    private static final String ELEMENT_DATA_UNIT = "data_unit";

    /**
     * data_sisankanrikaista 要素文字列です。
     */
    private static final String ELEMENT_DATA_SISANKANRIKAISTA = "data_sisankanrikaista";

    /**
     * data_sisankanrijigyousyo 要素文字列です。
     */
    private static final String ELEMENT_DATA_SISANKANRIJIGYOUSYO = "data_sisankanrijigyousyo";

    /**
     * data_setubishikenflg 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBISHIKENFLG = "data_setubishikenflg";

    /**
     * data_setubisinsetsuflg 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBISINSETSUFLG = "data_setubisinsetsuflg";

    /**
     * data_setubikeihoumasukuflg 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBIKEIHOUMASUKUFLG = "data_setubikeihoumasukuflg";

    /**
     * data_setubiteidenmasukuflg 要素文字列です。
     */
    private static final String ELEMENT_DATA_SETUBITEIDENMASUKUFLG = "data_setubiteidenmasukuflg";

    /**
     * data_keiho 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEIHO = "data_keiho";

    /**
     * data_keihosyubetsu 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEIHOSYUBETSU = "data_keihosyubetsu";

    /**
     * data_kyouyuflg 要素文字列です。
     */
    private static final String ELEMENT_DATA_KYOUYUFLG = "data_kyouyuflg";

    /**
     * data_genrecv 要素文字列です。
     */
    private static final String ELEMENT_DATA_GENRECV = "data_genrecv";

    /**
     * data_keihonaiyo 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEIHONAIYO = "data_keihonaiyo";

    /**
     * data_gendate 要素文字列です。
     */
    private static final String ELEMENT_DATA_GENDATE = "data_gendate";

    /**
     * data_recvdate 要素文字列です。
     */
    private static final String ELEMENT_DATA_RECVDATE = "data_recvdate";

    /**
     * data_keisoku 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEISOKU = "data_keisoku";

    /**
     * data_keisokunaiyo 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEISOKUNAIYO = "data_keisokunaiyo";

    /**
     * data_keisokuchi 要素文字列です。
     */
    private static final String ELEMENT_DATA_KEISOKUCHI = "data_keisokuchi";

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
     * 設置フロア名称の文字列長です。
     */
    private static final int LEN_FLOOR_NM = 10;

    /**
     * 監視装置名称の文字列長です。
     */
    private static final int LEN_SOT_NM = 30;

    /**
     * 資産管理事業所名称の文字列長です。
     */
    private static final int LEN_SISNJGSH_NM = 40;

    /**
     * 警報種別名称の文字列長です。
     */
    private static final int LEN_KEIHOUSBT_NM = 10;

    /**
     * 警報内容名称の文字列長です。
     */
    private static final int LEN_KEIHOU_NM = 30;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private XMLCreator() {
    }

    /**
     * <p>[概 要] 連絡・配信機能受渡パラメータのi-mode出力用帳票出力イメージXMLを作成します。</p>
     * <p>[詳 細] i-mode出力用帳票出力イメージXML
     * <pre>
     * root
     *  ┗imode
     *      ┣output_date
     *      ┃ ┗data_syuturyokunichiij
     *      ┣data_area
     *      ┃ ┣data_keniki
     *      ┃ ┗data_svcenter
     *      ┣data_bil
     *      ┃ ┣data_bill
     *      ┃ ┣data_billshisan
     *      ┃ ┣data_eng
     *      ┃ ┣data_sagyo
     *      ┃ ┣data_mflg
     *      ┃ ┣data_rest
     *      ┃ ┗data_floor
     *      ┣data_setubijyoho
     *      ┃ ┣data_setubikyoyuu
     *      ┃ ┣data_setubikobetsu
     *      ┃ ┣data_gouki
     *      ┃ ┣data_unit
     *      ┃ ┣data_sisankanrikaista
     *      ┃ ┣data_sisankanrijigyousyo
     *      ┃ ┣data_setubishikenflg
     *      ┃ ┣data_setubisinsetsuflg
     *      ┃ ┣data_setubikeihoumasukuflg
     *      ┃ ┗data_setubiteidenmasukuflg
     *      ┣data_keiho
     *      ┃ ┣data_keihosyubetsu
     *      ┃ ┣data_kyouyuflg
     *      ┃ ┣data_genrecv
     *      ┃ ┣data_keihonaiyo
     *      ┃ ┣data_gendate
     *      ┃ ┗data_recvdate
     *      ┗data_keisoku*
     *         ┣data_keisokunaiyo
     *         ┗data_keisokuchi
     * </pre>
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @param param XML作成メソッドパラメータ
     * @return 連絡・配信機能の i-mode 用帳票を行う時の XML
     * @throws ParserConfigurationException XMLのスキーマが例外の場合
     * @throws TransformerException 変換例外の場合
     */
    public static String createiModeXML(XMLCreatorParameters param)
        throws ParserConfigurationException, TransformerException {

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();

        Document plainDocument = documentBuilder.newDocument();

        // <imode> 要素を作成
        Element elementImode = plainDocument.createElement(ELEMENT_IMODE);

        // CWK2-0149 SI4 削除開始
        // // <imode_mail> 要素を作成
        // Element elementIModeMail = plainDocument.createElement(ELEMENT_IMODE_MAIL);
        //
        // // <imode> 要素に <imode_mail> 要素を追加
        // elementImode.appendChild(elementIModeMail);
        //
        // // <anchor_url> 要素を作成
        // Element elementAnchorUrl = plainDocument.createElement(ELEMENT_ANCHOR_URL);
        //
        // // <imode_mail> 要素に <anchor_url> 要素を追加
        // elementIModeMail.appendChild(elementAnchorUrl);
        // CWK2-0149 SI4 削除終了

        // <output_date> 要素を作成
        Element elementOutputDate = plainDocument.createElement(ELEMENT_OUTPUT_DATE);

        // <imode> 要素に <output_date> 要素を追加
        elementImode.appendChild(elementOutputDate);

        // <data_syuturyokunichiij> 要素を作成
        Element elementDataSyuturyokunichiij =
            plainDocument.createElement(ELEMENT_DATA_SYUTURYOKUNICHIIJ);

        // <data_syuturyokunichiij> 要素にテキストノード(システム日時 MM/dd HH:mm)を追加
        elementDataSyuturyokunichiij.appendChild(plainDocument
                .createTextNode(TextHelper.formatDate(new Date())));

        // <output_date> 要素に <data_syuturyokunichiij> 要素を追加
        elementOutputDate.appendChild(elementDataSyuturyokunichiij);

        // <data_area> 要素を作成
        Element elementDataArea = plainDocument.createElement(ELEMENT_DATA_AREA);

        // <imode> 要素に <data_area> 要素を追加
        elementImode.appendChild(elementDataArea);

        // 県域
        // <data_keniki> 要素を作成
        Element elementDataKeniki = plainDocument.createElement(ELEMENT_DATA_KENIKI);

        // <data_keniki> 要素にテキストノードを追加
        elementDataKeniki.appendChild(plainDocument.createTextNode(
                nullToQuestion(param.getEigyoNm(), LEN_EIGYO_NM)));

        // <data_area> 要素に <data_keniki> 要素を追加
        elementDataArea.appendChild(elementDataKeniki);

        // サービスセンタ
        // <data_svcenter> 要素を作成
        Element elementDataSvCenter = plainDocument.createElement(ELEMENT_DATA_SVCENTER);

        // <data_svcenter> 要素にテキストノードを追加
        elementDataSvCenter.appendChild(plainDocument.createTextNode(
                nullToQuestion(param.getScNm(), LEN_SC_NM)));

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
                nullToQuestion(param.getBlRank(), LEN_BLRANK)
                + nullToQuestion(param.getBillNm(), LEN_BILL_NM)));

        // <data_bil> 要素に <data_bill> 要素を追加
        elementDataBil.appendChild(elementDataBill);

        // ビル資産管理会社
        // <data_billshisan> 要素を作成
        Element elementDataBillShisan = plainDocument.createElement(ELEMENT_DATA_BILLSHISAN);

        // <data_billshisan> 要素にテキストノードを追加
        elementDataBillShisan.appendChild(plainDocument.createTextNode(
                nullToQuestion(param.getSisnkaiNm(), LEN_SISNKAI_NM)));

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

        // 特定作業中
        // <data_sagyo> 要素を作成
        Element elementDataSagyo = plainDocument.createElement(ELEMENT_DATA_SAGYO);

        // <data_sagyo> 要素にテキストノードを追加
        elementDataSagyo.appendChild(plainDocument.createTextNode(
                getTokuteiOnNm(param.getTokuteiOnFlg())));

        // <data_bil> 要素に <data_sagyo> 要素を追加
        elementDataBil.appendChild(elementDataSagyo);

        // Ｍ系異常
        // <data_mflg> 要素を作成
        Element elementDataMFlg = plainDocument.createElement(ELEMENT_DATA_MFLG);

        // <data_mflg> 要素にテキストノードを追加
        elementDataMFlg.appendChild(plainDocument.createTextNode(
                getMTroublecNm(param.getNewestMTroublecFlg())));

        // <data_bil> 要素に <data_mflg> 要素を追加
        elementDataBil.appendChild(elementDataMFlg);

        // ＲＥ試験中
        // <data_rest> 要素を作成
        Element elementDataRest = plainDocument.createElement(ELEMENT_DATA_REST);

        // <data_rest> 要素にテキストノードを追加
        elementDataRest.appendChild(plainDocument.createTextNode(
                getResikenNm(param.getNewestResikenFlg())));

        // <data_bil> 要素に <data_rest> 要素を追加
        elementDataBil.appendChild(elementDataRest);

        // 設置フロア
        // <data_floor> 要素を作成
        Element elementDataFloor = plainDocument.createElement(ELEMENT_DATA_FLOOR);

        // <data_floor> 要素にテキストノードを追加
        elementDataFloor.appendChild(plainDocument.createTextNode(
                nullToQuestion(param.getNewestFloorNm(), LEN_FLOOR_NM)));

        // <data_bil> 要素に <data_floor> 要素を追加
        elementDataBil.appendChild(elementDataFloor);

        // <data_setubijyoho> 要素を作成
        Element elementDataSetubijyoho = plainDocument.createElement(ELEMENT_DATA_SETUBIJYOHO);

        // <imode> 要素に <data_setubijyoho> 要素を追加
        elementImode.appendChild(elementDataSetubijyoho);

        // 監視装置名称（共通）
        // <data_setubikyoyuu> 要素を作成
        Element elementDataSetubikyoyuu = plainDocument.createElement(ELEMENT_DATA_SETUBIKYOYUU);

        // <data_setubikyoyuu> 要素にテキストノードを追加
        elementDataSetubikyoyuu.appendChild(plainDocument.createTextNode(
                nullToQuestion(param.getNewestSotNm1(), LEN_SOT_NM)));

        // <data_setubijyoho> 要素に <data_setubikyoyuu> 要素を追加
        elementDataSetubijyoho.appendChild(elementDataSetubikyoyuu);

        // 監視装置名称（個別）
        // <data_setubikobetsu> 要素を作成
        Element elementDataSetubikobetsu = plainDocument.createElement(ELEMENT_DATA_SETUBIKOBETSU);

        // <data_setubikobetsu> 要素にテキストノードを追加
        elementDataSetubikobetsu.appendChild(plainDocument.createTextNode(
                nullToHyphen(param.getNewestSotNm2())));

        // <data_setubijyoho> 要素に <data_setubikobetsu> 要素を追加
        elementDataSetubijyoho.appendChild(elementDataSetubikobetsu);

        // 号器
        // <data_gouki> 要素を作成
        Element elementDataGouki = plainDocument.createElement(ELEMENT_DATA_GOUKI);

        // <data_gouki> 要素にテキストノードを追加
        elementDataGouki.appendChild(plainDocument.createTextNode(
                intNullToEmpty(param.getNewestGoki())));

        // <data_setubijyoho> 要素に <data_gouki> 要素を追加
        elementDataSetubijyoho.appendChild(elementDataGouki);

        // ユニット数
        // <data_unit> 要素を作成
        Element elementDataUnit = plainDocument.createElement(ELEMENT_DATA_UNIT);

        // <data_unit> 要素にテキストノードを追加
        elementDataUnit.appendChild(plainDocument.createTextNode(
                intNullToEmpty(param.getNewestUnitSu())));

        // <data_setubijyoho> 要素に <data_unit> 要素を追加
        elementDataSetubijyoho.appendChild(elementDataUnit);

        // 設備資産管理会社
        // <data_sisankanrikaista> 要素を作成
        Element elementDataSisnkanrikaista =
            plainDocument.createElement(ELEMENT_DATA_SISANKANRIKAISTA);

        // <data_sisankanrikaista> 要素にテキストノードを追加
        elementDataSisnkanrikaista.appendChild(plainDocument.createTextNode(
                nullToQuestion(param.getSSisnkaiNm(), LEN_SISNKAI_NM)));

        // <data_setubijyoho> 要素に <data_sisankanrikaista> 要素を追加
        elementDataSetubijyoho.appendChild(elementDataSisnkanrikaista);

        // 設備資産管理事業所
        // <data_sisankanrijigyousyo> 要素を作成
        Element elementDataSisnkanriJigyousyo =
            plainDocument.createElement(ELEMENT_DATA_SISANKANRIJIGYOUSYO);

        // <data_sisankanrijigyousyo> 要素にテキストノードを追加
        elementDataSisnkanriJigyousyo.appendChild(plainDocument.createTextNode(
                nullToQuestion(param.getNewestSisnjgshNm(), LEN_SISNJGSH_NM)));

        // <data_setubijyoho> 要素に <data_sisankanrijigyousyo> 要素を追加
        elementDataSetubijyoho.appendChild(elementDataSisnkanriJigyousyo);

        // 装置試験中フラグ
        // <data_setubishikenflg> 要素を作成
        Element elementDataSetubishikenflg =
            plainDocument.createElement(ELEMENT_DATA_SETUBISHIKENFLG);

        // <data_setubishikenflg> 要素にテキストノードを追加
        elementDataSetubishikenflg.appendChild(plainDocument.createTextNode(
                getSikenNm(param.getNewestSikenFlg(), param.getNewestEnsikenFlg())));

        // <data_setubijyoho> 要素に <data_setubishikenflg> 要素を追加
        elementDataSetubijyoho.appendChild(elementDataSetubishikenflg);

        // 新設試験中フラグ
        // <data_setubisinsetsuflg> 要素を作成
        Element elementDataSetubisinsetsuflg =
            plainDocument.createElement(ELEMENT_DATA_SETUBISINSETSUFLG);

        // <data_setubisinsetsuflg> 要素にテキストノードを追加
        elementDataSetubisinsetsuflg.appendChild(plainDocument.createTextNode(
                getSinsetuNm(param.getNewestSinsetuFlg())));

        // <data_setubijyoho> 要素に <data_setubisinsetsuflg> 要素を追加
        elementDataSetubijyoho.appendChild(elementDataSetubisinsetsuflg);

        // 警報マスク中フラグ
        // <data_setubikeihoumasukuflg> 要素を作成
        Element elementDataSetubikeihoumasukuflg =
            plainDocument.createElement(ELEMENT_DATA_SETUBIKEIHOUMASUKUFLG);

        // <data_setubikeihoumasukuflg> 要素にテキストノードを追加
        elementDataSetubikeihoumasukuflg.appendChild(plainDocument.createTextNode(
                getKeihoMskcNm(param.getNewestKeihoMskcFlg())));

        // <data_setubijyoho> 要素に <data_setubikeihoumasukuflg> 要素を追加
        elementDataSetubijyoho.appendChild(elementDataSetubikeihoumasukuflg);

        // 停電マスク中フラグ
        // <data_setubiteidenmasukuflg> 要素を作成
        Element elementDataSetubiteidenmasukuflg =
            plainDocument.createElement(ELEMENT_DATA_SETUBITEIDENMASUKUFLG);

        // <data_setubiteidenmasukuflg> 要素にテキストノードを追加
        elementDataSetubiteidenmasukuflg.appendChild(plainDocument.createTextNode(
                getTidenMskcNm(param.getNewestTidenmskcFlg())));

        // <data_setubijyoho> 要素に <data_setubiteidenmasukuflg> 要素を追加
        elementDataSetubijyoho.appendChild(elementDataSetubiteidenmasukuflg);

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
                nullToQuestion(param.getNewestKeihousbtNm(), LEN_KEIHOUSBT_NM)));

        // <data_keiho> 要素に <data_keihosyubetsu> 要素を追加
        elementDataKeiho.appendChild(elementDataKeihosyubetsu);

        // 共有フラグ
        // <data_kyouyuflg> 要素を作成
        Element elementDataKyouyuflg =
            plainDocument.createElement(ELEMENT_DATA_KYOUYUFLG);

        // <data_kyouyuflg> 要素にテキストノードを追加
        elementDataKyouyuflg.appendChild(plainDocument.createTextNode(
                getKyoyuNm(param.getKyoyuFlg())));

        // <data_keiho> 要素に <data_kyouyuflg> 要素を追加
        elementDataKeiho.appendChild(elementDataKyouyuflg);

        // 発生・復旧識別
        // <data_genrecv> 要素を作成
        Element elementDataGenrecv =
            plainDocument.createElement(ELEMENT_DATA_GENRECV);

        // <data_genrecv> 要素にテキストノードを追加
        elementDataGenrecv.appendChild(plainDocument.createTextNode(
                getGenRestDisting(param.getGenRestDisting())));

        // <data_keiho> 要素に <data_genrecv> 要素を追加
        elementDataKeiho.appendChild(elementDataGenrecv);

        // 警報内容
        // <data_keihonaiyo> 要素を作成
        Element elementDataKeihonaiyo =
            plainDocument.createElement(ELEMENT_DATA_KEIHONAIYO);

        // <data_keihonaiyo> 要素にテキストノードを追加
        elementDataKeihonaiyo.appendChild(plainDocument.createTextNode(
                nullToQuestion(param.getNewestKeihouNm(), LEN_KEIHOU_NM)));

        // <data_keiho> 要素に <data_keihonaiyo> 要素を追加
        elementDataKeiho.appendChild(elementDataKeihonaiyo);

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

        // <data_gendate> 要素にテキストノードを追加
        elementDataRecvdate.appendChild(plainDocument.createTextNode(
                getDateString(param.getAlarmRestDt(), param.getRestKeihoDtSbt())));

        // <data_keiho> 要素に <data_recvdate> 要素を追加
        elementDataKeiho.appendChild(elementDataRecvdate);

        // 計測値
        for (int i = 0; i < param.getMeasValList().size(); i++) {

            // 計測値情報を取得
            MeasureValueUtil.MeasureValueParameters params =
                (MeasureValueUtil.MeasureValueParameters) param.getMeasValList().get(i);

            List measValueList = getMeasValue(params);

            // 編集した計測値を設定する
            for (int j = 0; j < measValueList.size(); j++) {

                MeasValue measValue = (MeasValue) measValueList.get(j);

                // <data_keisoku> 要素を作成
                Element elementDataKeisoku = plainDocument.createElement(ELEMENT_DATA_KEISOKU);

                // <data_keisokunaiyo> 要素を作成
                Element elementDataKeisokunaiyo =
                    plainDocument.createElement(ELEMENT_DATA_KEISOKUNAIYO);

                // <data_keisokunaiyo> 要素にテキストノードを追加
                elementDataKeisokunaiyo.appendChild(plainDocument.createTextNode(
                        measValue.getKeisokuNm()));

                // <data_keisoku> 要素に <data_keisokunaiyo> 要素を追加
                elementDataKeisoku.appendChild(elementDataKeisokunaiyo);

                // <data_keisokuchi> 要素を作成
                Element elementDataKeisokuchi =
                    plainDocument.createElement(ELEMENT_DATA_KEISOKUCHI);

                // <data_keisokuchi> 要素にテキストノードを追加
                elementDataKeisokuchi.appendChild(plainDocument.createTextNode(
                        measValue.getKeisoku()));

                // <data_keisoku> 要素に <data_keisokuchi> 要素を追加
                elementDataKeisoku.appendChild(elementDataKeisokuchi);

                // <imode> 要素に <data_keisoku> 要素を追加
                elementImode.appendChild(elementDataKeisoku);
            }
        }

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
                }
            }
        }
    }

    /**
     * 空文字を表します。
     */
    private static final String EMPTY = "";

    /**
     * 「？」文字列です。
     */
    private static final String DOUBLE_QUESTION = "？";

    /**
     * 「－」文字列です。
     */
    private static final String DOUBLE_HYPHEN = "－";

    /**
     * 「有り」文字列です。
     */
    private static final String ARI = "有";

    /**
     * 「無し」文字列です。
     */
    private static final String NASI = "無";

    /**
     * 「共有」文字列です。
     */
    private static final String KYOYU = "（共有）";

    /**
     * 「特定作業あり」文字列です。
     */
    private static final String TOKUTEI_ON = "特定作業有り";

    /**
     * 「Ｍ系異常」文字列です。
     */
    private static final String M_TROUBLE = "Ｍ系異常";

    /**
     * 「ＲＥ試験中」文字列です。
     */
    private static final String RE_SIKEN = "ＲＥ試験中";

    /**
     * 「試験中」文字列です。
     */
    private static final String SIKEN = "試験中";

    /**
     * 「新設中」文字列です。
     */
    private static final String SINSETU = "新設中";

    /**
     * 「停電マスク中」文字列です。
     */
    private static final String TIDEN_MASK = "停電マスク中";

    /**
     * 「警報マスク中」文字列です。
     */
    private static final String KEIHO_MASK = "警報マスク中";

    /**
     * 「発生」文字列です。
     */
    private static final String GENERATING = "発生";

    /**
     * 「復旧」文字列です。
     */
    private static final String RESTORATION = "復旧";

    /**
     * <p>[概 要] 文字列がnullの場合、桁数分の「？」に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 入力値
     * @param length 文字列長
     * @return 変換後文字列
     */
    private static String nullToQuestion(String value, int length) {

        if (value == null) {
            return StringUtil.rightPadding(new String(), DOUBLE_QUESTION, length);
        }
        return value;
    }

    /**
     * <p>[概 要] 文字列がnullの場合、「－」に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 入力値
     * @return 変換後文字列
     */
    private static String nullToHyphen(String value) {

        if (value == null) {
            return DOUBLE_HYPHEN;
        }
        return value;
    }

    /**
     * <p>[概 要] int型の論理nullを文字列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 入力値
     * @return 変換後文字列
     */
    private static String intNullToEmpty(int value) {

        if (value == NullValueConstants.INT_NULL) {
            return EMPTY;
        }
        return String.valueOf(value);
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
        // v2_2-15変更行
        //StringBuffer sb = new StringBuffer(TextHelper.formatDate(date));
        StringBuffer sb = new StringBuffer(TextHelper.formatDate3(date));

        // 警報日時識別(発生)の判定
        if (keihoDtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
            // 初期情報の場合
            // ()で括る
            sb.insert(0, "(").append(")");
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
            default:
                break;
        }
        return sb.toString();
    }

    /**
     * <p>[概 要] 特定作業中文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tokuteiOnFlg 特定作業中フラグ
     * @return 特定作業中文字列
     */
    private static String getTokuteiOnNm(int tokuteiOnFlg) {

        if (tokuteiOnFlg == TokuteiOnFlgConstants.FLAG_ON) {

            return TOKUTEI_ON;
        }
        return EMPTY;
    }

    /**
     * <p>[概 要] Ｍ系異常文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mTroublecFlg Ｍ系異常中フラグ
     * @return Ｍ系異常文字列
     */
    private static String getMTroublecNm(int mTroublecFlg) {

        if (mTroublecFlg == MainDuringTrblFlagConstants.TROUBLE) {
            return M_TROUBLE;
        }
        return EMPTY;
    }

    /**
     * <p>[概 要] ＲＥ試験中文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resikenFlg ＲＥ試験中フラグ
     * @return ＲＥ試験中文字列
     */
    private static String getResikenNm(int resikenFlg) {

        if (resikenFlg == ReSikenFlgConstants.FLAG_ON) {
            return RE_SIKEN;
        }
        return EMPTY;
    }

    /**
     * <p>[概 要] 試験中文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenFlg 装置試験中フラグ
     * @param ensikenFlg 遠隔試験中フラグ
     * @return 試験中文字列
     */
    private static String getSikenNm(int sikenFlg, int ensikenFlg) {

        if (sikenFlg == SikenFlgConstants.FLAG_ON
                || ensikenFlg == EnsikenFlgConstants.FLG_TEST) {

            return SIKEN;
        }
        return EMPTY;
    }

    /**
     * <p>[概 要] 新設中文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sinsetuFlg 新設中試験モードフラグ
     * @return 新設中文字列
     */
    private static String getSinsetuNm(int sinsetuFlg) {

        if (sinsetuFlg == SinsetuFlgConstants.FLAG_ON) {

            return SINSETU;
        }
        return EMPTY;
    }

    /**
     * <p>[概 要] 停電マスク中文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tidenMskcFlg 停電マスク中フラグ
     * @return 停電マスク中文字列
     */
    private static String getTidenMskcNm(int tidenMskcFlg) {

        if (tidenMskcFlg == TidenMskcFlgConstants.FLG_MASK) {
            return TIDEN_MASK;
        }
        return EMPTY;
    }

    /**
     * <p>[概 要] 警報マスク中文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoMskcFlg 警報マスク中フラグ
     * @return 警報マスク中文字列
     */
    private static String getKeihoMskcNm(int keihoMskcFlg) {

        if (keihoMskcFlg == KeihoMskcFlgConstants.MASK) {
            return KEIHO_MASK;
        }
        return EMPTY;
    }

    /**
     * <p>[概 要] 共有フラグ文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kyoyuFlg 共有フラグ
     * @return 共有フラグ文字列
     */
    private static String getKyoyuNm(int kyoyuFlg) {

        if (kyoyuFlg == KyoyuFlgConstants.EXIST) {
            return KYOYU;
        }
        return EMPTY;
    }

    /**
     * <p>[概 要] 発生／復旧文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param genRestDisting 発生・復旧識別フラグ
     * @return 発生／復旧文字列
     */
    private static String getGenRestDisting(int genRestDisting) {

        if (genRestDisting == GenRestDistingConstants.GENERATING) {
            return GENERATING;
        }
        return RESTORATION;
    }

    /**
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param params 計測値情報
     * @return 計測値
     */
    private static List getMeasValue(MeasureValueUtil.MeasureValueParameters params) {

        List measValueList = new ArrayList(2);

        // 計測内容と計測値を編集
        String[] name = MeasureValueUtil.measureContent(params);
        String[] value = MeasureValueUtil.measureValue(params);

        // 計測内容と計測値いずれかが null のデータは読み捨てる
        for (int i = 0; i < name.length; i++) {
            if (name[i] == null || value[i] == null) {
                continue;
            }
            MeasValue measValue = new MeasValue();
            measValue.setKeisokuNm(name[i]);
            measValue.setKeisoku(value[i].replaceAll(" ", ""));

            measValueList.add(measValue);
        }
        return measValueList;
    }


    /**
     * <p>[概 要] 計測内容と編集後の計測値を格納する内部クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 原口 雅則
     */
    private static class MeasValue {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: XMLCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 計測内容です。
         */
        private String keisokuNm;

        /**
         * 計測値です。
         */
        private String keisoku;

        /**
         * <p>[概 要] 計測内容を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 計測内容
         */
        public String getKeisokuNm() {
            return keisokuNm;
        }

        /**
         * <p>[概 要] 計測内容を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeisokuNm 計測内容
         */
        public void setKeisokuNm(String newKeisokuNm) {
            keisokuNm = newKeisokuNm;
        }

        /**
         * <p>[概 要] 計測値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 計測値
         */
        public String getKeisoku() {
            return keisoku;
        }

        /**
         * <p>[概 要] 計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeisoku 計測値
         */
        public void setKeisoku(String newKeisoku) {
            keisoku = newKeisoku;
        }

        /**
         * <p>[概 要] オブジェクトの文字列表現を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return このオブジェクトの文字列表現
         */
        public String toString() {

            StringBuffer sb = new StringBuffer();

            // 計測内容
            sb.append("keisokuNm = ");
            sb.append(keisokuNm);
            // 計測値
            sb.append(", keisoku = ");
            sb.append(keisoku);

            return sb.toString();
        }
    }
}

/*
 * $Log: XMLCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
