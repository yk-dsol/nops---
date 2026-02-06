package jp.co.ntt_f.ops.operation.common.bizcomponent.checkinfochg;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.base.util.misc.XMLUtil;
import jp.co.ntt_f.ops.common.constants.ColorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// CWK2-0013MA 削除行
//import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiKbnCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.util.misc.XmlChgUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;


/**
 * <p>[概 要] 診断情報変換処理を実行します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/24 CWK2-0089 SI3 対応。
 *            2006/03/31 CWK2-0063 SI4 対応。
 *            2006/04/14 CWK2-0284 PT 対応。
 *            2006/06/19 CWK2-0171 PT2 対応。
 *            2006/08/23 CWK2-0013 MA 対応。
 *            2006/09/22 CWK2-0173 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/02/24 藤本 薫 CWK2-0089 SI3 JTEST改善
 * @author 2006/03/31 藤本 薫 CWK2-0063 SI4 バグ修正
 * @author 2006/04/14 藤本 薫 CWK2-0284 PT バグ修正
 * @author 2006/06/19 野崎 啓史 CWK2-0171 PT2 故障対応
 * @author 2006/08/23 野崎 啓史 CWK2-0013 MA 故障対応
 * @author 2006/09/22 野崎 啓史 CWK2-0173 MA 故障対応
 */
public final class CheckInfoChgBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoChgBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "診断情報変換処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CheckInfoChgBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoChgBC.class);

    /**
     * 全角スペースです。
     */
    private static final String SPACE_ZEN = "　";

    /**
     * 半角スペースです。
     */
    private static final String SPACE_HAN = " ";

    /**
     * 「？」15文字です。
     */
    private static final String QUESTION_15 = "？？？？？？？？？？？？？？？";

    /**
     * 異常サイン「異常」です。
     */
    private static final int TRBL_SIGN_ABNORMAL = 1;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public CheckInfoChgBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 診断情報変換処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 診断情報変換処理に失敗した場合
     * @throws EscapeBusinessComponentException 診断情報変換処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // パラメータ取得
            CheckInfoChgBO paramBO = (CheckInfoChgBO) context.get(CheckInfoChgBO.PARAM_KEY);
            if (MHH.isDebug()) {
                MHH.debug("診断情報変換処理パラメータ：" + paramBO);
            }

            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 診断情報取得
            CheckInfoGetBO condBO = new CheckInfoGetBO();
            condBO.setSotiId(paramBO.getSotiId());                  // 監視装置ID
            condBO.setShindanG(paramBO.getShindanG());              // 診断グループ識別
            condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);        // 現用フラグ
            CheckInfoGetDAO getDAO = new CheckInfoGetDAO(paramBO.getUserId());
            Iterator it = getDAO.select(conn, condBO).iterator();
            if (!it.hasNext()) {
                // 対象データがない場合は処理終了
                return;
            }
            // レコード更新者設定
            String recUpdateId = StringUtil.toNull(paramBO.getPersonalUserId()) == null
                            ? paramBO.getFunctionId() : paramBO.getPersonalUserId();

            // 対象レコード数分、繰り返し
            while (it.hasNext()) {

                CheckInfoGetBO checkInfoBO = (CheckInfoGetBO)it.next();

                UpdateClause updClause = new UpdateClause();
                WhereClause where = new WhereClause();
                where.longColumn("A_SINDAN_ID").equal(checkInfoBO.getSindanId());
                HintClause hint = new HintClause();
                hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

// CWK2-0171PT2 修正開始
//                if (checkInfoBO.getSindan1() != null) {
//                    // 診断情報1が設定されている場合
//                    // XML編集
//                    // CWK2-0284PT 修正行
//                    // String sindan2 = formatXML(conn, checkInfoBO, paramBO.getUserId());
//                    String sindan2 = formatXML(conn, checkInfoBO, paramBO.getFunctionName(), paramBO.getUserId());
//                    // 診断テーブル更新
//                    updClause.stringColumn("A_SINDAN2").setValue(sindan2);
//                    updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//                    updClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
//                    SimpleSQLExecuter.update(conn, "E_SINDAN", updClause, where, hint, true);
//                }
//
//                if (!it.hasNext()) {
//                    // 最終レコードの場合
//                    // 診断終了更新(継続フラグ→継続なし)
//                    updClause.clear();
//                    updClause.intColumn("A_KIZOKU_FLG").setValue(KizokuFlgConstants.FLAG_OFF);
//                    updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//                    updClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
//                    SimpleSQLExecuter.update(conn, "E_SINDAN", updClause, where, hint, true);
//                }
                if (checkInfoBO.getSindan1() != null) {
                    // 診断情報1が設定されている場合
                    // XML編集
                    String sindan2 = formatXML(conn, checkInfoBO, paramBO.getFunctionName(), paramBO.getUserId());
                    updClause.stringColumn("A_SINDAN2").setValue(sindan2);
                }
                // CWK2-0013MA 削除開始
                //if (!it.hasNext()) {
                //    // 最終レコードの場合
                //    // 診断フラグ→継続なし
                //    updClause.intColumn("A_KIZOKU_FLG").setValue(KizokuFlgConstants.FLAG_OFF);
                //}
                // CWK2-0013MA 削除終了
                updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
                SimpleSQLExecuter.updateWait(conn, "E_SINDAN", updClause, where, hint);
// CWK2-0171PT2 修正終了

            }

        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (ParserConfigurationException e) {
            // DocumentBuilderを生成できない場合
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (TransformerException e) {
            // 変換処理に失敗した場合
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 診断情報をXMLに編集した結果を返します。</p>
     * <p>[詳 細] 診断情報形式ごとに編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param checkInfoBO 診断情報
     * @param funtionName 実行機能名
     * @param userId ユーザID
     * @return 編集結果
     * @throws SQLException データベースアクセスエラー
     * @throws ParserConfigurationException DocumentBuilderを生成できない場合
     * @throws TransformerException 変換処理に失敗した場合
     * @throws BusinessComponentException 診断情報の形式が不正だった場合
     * @throws EscapeBusinessComponentException 診断情報の形式が不正だった場合
     */
    // CWK2-0284PT 修正開始
    // public String formatXML(DBConnection conn, CheckInfoGetBO checkInfoBO, String userId)
    //     throws SQLException, ParserConfigurationException, TransformerException, BusinessComponentException {
    public String formatXML(DBConnection conn, CheckInfoGetBO checkInfoBO, String funtionName, String userId)
                throws SQLException, ParserConfigurationException, TransformerException,
                        BusinessComponentException, EscapeBusinessComponentException {
    // CWK2-0284PT 修正終了

        // 診断情報1を形式ごとにリストにして取得
        // CWK2-0284PT 修正行
        // List list = XmlChgUtil.getFormatList(checkInfoBO.getSindan1());
        List list = XmlChgUtil.getFormatList(checkInfoBO.getSindan1(), funtionName, userId);
        // ドキュメント生成
        Document doc = XMLUtil.createDocument();
        // ルート要素生成
        Element root = doc.createElement("OperationInf");
        // 診断情報1の数分繰返し
        for (int i = 0; i < list.size(); i++) {
            // Listの中の診断情報1を取得
            String sindan1 = list.get(i).toString();
            // 診断情報形式を取得
            int formatType = getCheckFormatType(sindan1);
            // Form要素生成
            Element elementForm = doc.createElement("Form");
            // NO属性
            Attr attrNo = doc.createAttribute("No");
            attrNo.setValue(String.valueOf(formatType));
            elementForm.setAttributeNode(attrNo);
            // 診断情報形式ごとに編集
            switch (formatType) {
            case 1:
                // 診断情報形式1の編集
                formatCheckInfo1(doc, elementForm, sindan1);
                break;
            case 2:
                // 診断情報形式2の編集
                formatCheckInfo2(doc, elementForm, conn, checkInfoBO, userId, sindan1);
                break;
            case 3:
                // 診断情報形式3の編集
                formatCheckInfo3(doc, elementForm, conn, checkInfoBO, sindan1);
                break;
            case 4:
                // 診断情報形式4の編集
                formatCheckInfo4(doc, elementForm, sindan1);
                break;
            case 5:
                // 診断情報形式5の編集
                formatCheckInfo5(doc, elementForm, conn, checkInfoBO, sindan1);
                break;
            default:
                // 診断情報形式が不正(チェック済みなので起こりえない)
                throw new BusinessComponentException("診断情報形式が不正です。");
            }
            // ルートにForm追加
            root.appendChild(elementForm);
        }

        //ドキュメントにルート追加
        doc.appendChild(root);

        // 文字列として出力
        return XMLUtil.toString(doc);
    }

    /**
     * <p>[概 要] 診断情報形式1を編集します。</p>
     * <p>[詳 細] 時計データを編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param sindan1 診断情報1
     */
    private void formatCheckInfo1(Document doc, Element elementForm, String sindan1) {

        if (MHH.isDebug()) {
            MHH.debug("診断情報形式1編集 診断情報1：" + sindan1);
        }

        // 属性の値
        // CWK2-0173MA 修正行
        //final int position = 23; // 表示開始桁位置
        final int position = 31; // 表示開始桁位置
        // 日時を取得
        String date = sindan1.substring(1);
        StringBuffer timeVal = new StringBuffer();
        timeVal.append("診断情報作成日時");
        timeVal.append(SPACE_ZEN);
        timeVal.append(formatDate(date));
        // Time要素を追加
        appendChildElement(doc, elementForm, "Time", timeVal.toString(), position,
                        ColorCdConstants.BLACK);
    }

    /**
     * <p>[概 要] 診断情報形式2を編集します。</p>
     * <p>[詳 細] 情報データを編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param conn DBコネクション
     * @param checkInfoBO 診断情報
     * @param userId ユーザID
     * @param sindan1 診断情報1
     * @throws SQLException データベースアクセスエラー
     */
    private void formatCheckInfo2(Document doc, Element elementForm, DBConnection conn,
                     CheckInfoGetBO checkInfoBO, String userId, String sindan1) throws SQLException {

        // 情報番号
        int infoNum = Integer.parseInt(sindan1.substring(1));
        // 情報番号の判定
        if (1 <= infoNum && infoNum <= 49) {
            // 情報番号が1～49(診断情報システム固定データ)の場合
            if (MHH.isDebug()) {
                MHH.debug("診断情報形式2(b)編集 診断情報：" + checkInfoBO);
            }
            // 診断情報内容を編集
            appendCheckNaiyo(doc, elementForm, conn, infoNum, 0, "");   // 診断設備グループCDは0

        } else if (101 <= infoNum && infoNum <= 196) {
            // 情報番号が101～196の場合
            if (checkInfoBO.getSotikbnCd() == SotiKbnCdConstants.TEMPT_UNIT) {
                // 装置区分CDが温度監視ユニットの場合
                if (MHH.isDebug()) {
                    MHH.debug("診断情報形式2(c)編集 診断情報：" + checkInfoBO);
                }
                // 計測チャネル番号
                final int measChannelNum = infoNum - 100;
                // センサー情報・監視装置情報取得
                SensorInfoGetBO condBO = new SensorInfoGetBO();

                // 装置番号＝００の場合は監視装置ID
                if (checkInfoBO.getSouchiNo().equals("00")) {
                    condBO.setSotiId(checkInfoBO.getSotiId());
                } else {
                    condBO.setSotiId(checkInfoBO.getKoSotiId());
                }
                condBO.setSensorChNo(measChannelNum);
                SensorInfoGetDAO getDAO = new SensorInfoGetDAO(userId);
                Iterator it = getDAO.select(conn, condBO).iterator();
                // 取得できなかった場合の値を設定
                // CWK2-0063 SI4 削除開始
                // String sotNm1 = QUESTION_15;
                // String space = "";
                // String sotNm2 = "";
                // String goki = "????";
                // CWK2-0063 SI4 削除終了
                String pointNm = QUESTION_15;
                if (it.hasNext()) {
                    SensorInfoGetBO record = (SensorInfoGetBO) it.next();
                    // CWK2-0063 SI4 削除開始
                    // sotNm1 = record.getSotNm1();
                    // space = SPACE_HAN;
                    // sotNm2 = record.getSotNm2();
                    // goki = StringUtil.leftPadding(String.valueOf(record.getGoki()), SPACE_HAN, 4);
                    // CWK2-0063 SI4 削除終了
                    pointNm = record.getPointNm();
                }
                // 要素内容編集
                StringBuffer detailVal = new StringBuffer();
                // CWK2-0063 SI4 削除開始
                // detailVal.append(SPACE_ZEN);
                // detailVal.append(sotNm1);
                // detailVal.append(space);
                // detailVal.append(sotNm2);
                // detailVal.append(goki);
                // CWK2-0063 SI4 削除終了
                detailVal.append(SPACE_ZEN);
                detailVal.append(pointNm);
                // 診断情報内容、センサー情報・監視装置情報を編集
                appendCheckNaiyo(doc, elementForm, conn, infoNum, checkInfoBO.getSindangrpCd(),
                                 detailVal.toString());

            } else {
                // 装置区分CDが温度監視ユニット以外の場合
                if (MHH.isDebug()) {
                    MHH.debug("診断情報形式2(d)編集 診断情報：" + checkInfoBO);
                }
                // 診断情報内容を編集
                appendCheckNaiyo(doc, elementForm, conn, infoNum, checkInfoBO.getSindangrpCd(), "");
            }

        } else {
            // 情報番号が1～49以外、101～196以外の場合
            if (MHH.isDebug()) {
                MHH.debug("診断情報形式2(d)編集 診断情報：" + checkInfoBO);
            }
            // 診断情報内容を編集
            appendCheckNaiyo(doc, elementForm, conn, infoNum, checkInfoBO.getSindangrpCd(), "");
        }
    }

    /**
     * <p>[概 要] 診断情報形式3を編集します。</p>
     * <p>[詳 細] 計測データを編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param conn DBコネクション
     * @param checkInfoBO 診断情報
     * @param sindan1 診断情報1
     * @throws SQLException データベースアクセスエラー
     */
    private void formatCheckInfo3(Document doc, Element elementForm, DBConnection conn,
                                   CheckInfoGetBO checkInfoBO, String sindan1) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("診断情報形式3編集 診断情報：" + checkInfoBO);
        }

        // 計測データ編集
        appendCheckMeas(doc, elementForm, conn, checkInfoBO, sindan1);
    }

    /**
     * <p>[概 要] 診断情報形式4を編集します。</p>
     * <p>[詳 細] 文字データを編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param sindan1 診断情報1
     */
    private void formatCheckInfo4(Document doc, Element elementForm, String sindan1) {

        if (MHH.isDebug()) {
            MHH.debug("診断情報形式4編集 診断情報1：" + sindan1);
        }

        // 属性の値
        final int position = 1; // 表示開始桁位置

        // Detail要素を追加
        appendChildElement(doc, elementForm, "Detail", sindan1.substring(3),
                                                position, ColorCdConstants.BLACK);
    }

    /**
     * <p>[概 要] 診断情報形式5を編集します。</p>
     * <p>[詳 細] 時計付きの計測データを編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param conn DBコネクション
     * @param checkInfoBO 診断情報
     * @param sindan1 診断情報1
     * @throws SQLException データベースアクセスエラー
     */
    private void formatCheckInfo5(Document doc, Element elementForm, DBConnection conn,
                                    CheckInfoGetBO checkInfoBO, String sindan1) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("診断情報形式5編集 診断情報：" + checkInfoBO);
        }

        // 計測データ編集、開始桁位置取得
        final int position = appendCheckMeas(doc, elementForm, conn, checkInfoBO, sindan1);
        // 日時部分を取得
        String date = sindan1.substring(10);
        StringBuffer timeVal = new StringBuffer();
        timeVal.append(SPACE_ZEN);
        timeVal.append(formatDate(date));
        // Time要素を追加
        appendChildElement(doc, elementForm, "Time", timeVal.toString(), position, ColorCdConstants.BLACK);
    }

    /**
     * <p>[概 要] 診断情報の診断情報形式を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sindan1 診断情報1
     * @return 診断情報形式
     */
    private int getCheckFormatType(String sindan1) {
        return Integer.parseInt(sindan1.substring(0, 1));
    }

    /**
     * <p>[概 要] 診断内容名称を要素として編集します。</p>
     * <p>[詳 細] 編集項目は診断内容テーブルから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param conn DBコネクション
     * @param infoNum 情報番号
     * @param sindangrpCd 診断設備グループＣＤ
     * @param detailVal Detail要素の値
     * @throws SQLException データベースアクセスエラー
     */
    private void appendCheckNaiyo(Document doc, Element elementForm, DBConnection conn,
                    int infoNum, int sindangrpCd, String detailVal) throws SQLException {

        // 属性の値を取得
        SelectClause selClause = new SelectClause();
        selClause.column("A_SINDAN_NAIYO_NM"); // 診断内容名称
        selClause.column("A_COLOR_CD"); // 表示色
        selClause.column("A_KETA"); // 桁位置
        WhereClause where = new WhereClause();
        where.intColumn("A_SINDAN_NAIYO_CD").equal(infoNum); // 診断内容ＣＤ
        where.intColumn("A_SINDANGRP_CD").equal(sindangrpCd); // 診断設備グループＣＤ
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        Iterator it = SimpleSQLExecuter.select(conn, "E_SINDAN_NAIYO", selClause, where, hint).iterator();
        // 取得できなかった場合の値を設定
        String sindanNaiyoNm = QUESTION_15;
        int keta = 1;
        int colorCd = 15;
        if (it.hasNext()) {
            Map record = (HashMap) it.next();
            sindanNaiyoNm = (String) record.get("A_SINDAN_NAIYO_NM");
            keta = ((BigDecimal) record.get("A_KETA")).intValue();
            colorCd = ((BigDecimal) record.get("A_COLOR_CD")).intValue();
        }
        // Detail要素を追加
        appendChildElement(doc, elementForm, "Detail", sindanNaiyoNm + detailVal, keta, colorCd);
    }

    /**
     * <p>[概 要] 診断計測情報を要素として編集します。</p>
     * <p>[詳 細] 編集項目は診断計測テーブルから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param conn DBコネクション
     * @param checkInfoBO 診断情報
     * @param sindan1 診断情報1
     * @return 次の要素の開始桁位置
     * @throws SQLException データベースアクセスエラー
     */
    private int appendCheckMeas(Document doc, Element elementForm, DBConnection conn,
                    CheckInfoGetBO checkInfoBO, String sindan1) throws SQLException {
        // 計測番号
        int measNum = Integer.parseInt(sindan1.substring(2, 4));
        SelectClause selClause = new SelectClause();
        selClause.column("A_SINDAN_KEISOKU_NM"); // 診断計測名称
        selClause.column("A_SINDAN_KEISOKU_TANI"); // 診断計測単位
        selClause.column("A_KETA"); // 桁位置
        WhereClause where = new WhereClause();
        where.intColumn("A_SINDAN_KEISOKU_CD").equal(measNum);
        where.intColumn("A_SINDANGRP_CD").equal(checkInfoBO.getSindangrpCd());
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        Iterator it = SimpleSQLExecuter.select(conn, "E_SINDAN_KEISOKU", selClause, where, hint).iterator();
        // 取得できなかった場合の値を設定
        String sindanKeisokuNm = QUESTION_15;
        String sindanKeisokuTani = "？？？";
        int keta = 1;
        if (it.hasNext()) {
            Map record = (HashMap) it.next();
            sindanKeisokuNm = (String) record.get("A_SINDAN_KEISOKU_NM");
            sindanKeisokuTani = (String) record.get("A_SINDAN_KEISOKU_TANI");
            keta = ((BigDecimal) record.get("A_KETA")).intValue();
        }
        // 計測値を取得
        String measVal = sindan1.substring(4, 10);
        // 要素内容編集
        StringBuffer detailVal = new StringBuffer();
        // 診断計測名称が15桁未満の場合後ろに全角スペースを設定
        detailVal.append(StringUtil.rightPadding(sindanKeisokuNm, SPACE_HAN, 30));
        detailVal.append(SPACE_ZEN);
        detailVal.append(measVal);
        detailVal.append(SPACE_ZEN);
        detailVal.append(sindanKeisokuTani);
        // 開始桁位置を取得
        int startPosition = keta;
        // Detail要素を追加
        appendChildElement(doc, elementForm, "Detail", detailVal.toString(),
                            startPosition, ColorCdConstants.BLACK);
        // Detail要素内容の桁数(バイト数)をプラス
        startPosition = startPosition + XmlChgUtil.lengthByte(detailVal.toString());
        // 異常サイン取得
        String unusualVal = SPACE_ZEN + "［異常値］";
        int trblSign = Integer.parseInt(sindan1.substring(1, 2));
        if (trblSign == TRBL_SIGN_ABNORMAL) {
            // 異常の場合
            // Unusual要素を追加
            appendChildElement(doc, elementForm, "Unusual", unusualVal, startPosition,
                            ColorCdConstants.RED);
        }
        // 異常値の桁数(バイト数)をプラス
        startPosition = startPosition + XmlChgUtil.lengthByte(unusualVal);
        // 次の要素の開始桁位置を返す
        return startPosition;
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
    private void appendChildElement(Document doc, Element parent, String childTagName,
                                      String childValue, int position, int color) {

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
     * <p>[詳 細] 月、日、時については、ゼロサプレス(半角空白に置換)します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date 日付書式 YYMMDDhhmm の文字列
     * @return フォーマットした日時
     */
    private String formatDate(String date) {

        String year = "20" + date.substring(0, 2); // 2000年より前は考慮しない
        String month = zeroSuppress(date.substring(2, 4));
        String day = zeroSuppress(date.substring(4, 6));
        String hour = zeroSuppress(date.substring(6, 8));
        String minute = date.substring(8, 10);
        // 分以外はゼロサプレス
        return year + "/" + month + "/" + day + SPACE_ZEN + hour + ":" + minute;
    }

    /**
     * <p>[概 要] 2桁の数字をゼロサプレス(半角空白に置換)して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 2桁の数字
     * @return ゼロサプレスした2桁の数字
     */
    private String zeroSuppress(String val) {
        if (val.charAt(0) == '0') {
            val = SPACE_HAN + val.charAt(1);
        }
        return val;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: CheckInfoChgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
