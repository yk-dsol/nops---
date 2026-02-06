package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.io.StringReader;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
//CWK2-0175MA 追加行
import java.sql.Clob;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.InputChecker;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
//CWK2-0083 SP 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.CtrlReqStatGroup;
//CWK2-0083 SP 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.IOpeStatGetInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconCtrlOpeStatRsltGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.OpeStatGetGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/**
 * <p>[概 要] 運転状態取得処理ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2005/11/29 CWK2-0206 PT 対応。
 *            2005/12/20 CWK2-0304 PT 対応。
 *            2006/03/27 CWK2-0417 PT 対応。
 *            2006/04/11 CWK2-0064 SI4 対応。
 *            2006/05/19 CWK2-0083 SP 対応。
 *            2006/06/06 CWK2-0095 PT2 対応。
 *            2006/07/03 CWK2-0177 PT2 対応。
 *            2006/09/14 CWK2-0174 PT2 対応。
 *            2006/09/22 CWK2-0175 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/03/27 前田 淳子 CWK2-0417 PT 故障対応
 * @author 2006/04/11 梅崎 聡 CWK2-0064 SI4 故障対応
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2006/06/06 梅崎 聡 CWK2-0095 PT2 故障対応
 * @author 2006/07/03 瀧宮 善正 CWK2-0177 PT2 故障対応
 * @author 2006/09/14 瀧宮 善正 CWK2-0174 PT2 故障対応
 * @author 2006/09/22 野崎 啓史 CWK2-0175 MA 故障対応
 */
public final class MACSAirconOpeStatGetBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconOpeStatGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * 運転状態複数採取中の場合に出力する画面用メッセージIDです。
     */
    private static final String OPESTAT_PLURALGET_MESSAGE = "CD04009";

    /**
     * 形式の異なる運転状態を受信し、破棄した場合にログ出力するメッセージです。
     */
    private static final String OPESTAT_INVALID_LOG = "LD04004";

    /**
     * 表示形式の違う運転状態を受信した場合に出力する画面用メッセージIDです。
     */
    private static final String OPESTAT_INVALID_MESSAGE = "CD04013";

    /**
     * 制御実行不可能な場合に出力するメッセージＩＤです。
     */
    private static final String CTRL_WARNING = "CD04012";

    /**
     * 制御依頼設備に警告が発生した場合に出力するメッセージＩＤです。
     */
    private static final String REQUEST_EQUIPCTRL_WARNING = "CD04018";

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("MACSAirconOpeStatGetBC");

    /**
     * XMLエンコードです。
     */
    private static final String ENCODE_XML = "SJIS";

    /**
     * 半角→全角のコードの差です。
     */
    private static final int CHAR_OFFSET = 65248;

    /**
     * 半角スペースです。
     */
    private static final String SPACE_HAN = " ";

    /**
     * 全角スペースです。
     */
    private static final String SPACE_ZEN = "　";

    /**
     * 全角ピリオドです。
     */
    private static final String PERIOD_ZEN = "．";

    /**
     * サイクル文字列(Ａサイクル)です。
     */
    private static final String A_CYCLE = "Ａサイクル";

    /**
     * サイクル文字列(Ｂサイクル)です。
     */
    private static final String B_CYCLE = "Ｂサイクル";

    /**
     * 結果が正常の場合に出力する文字列です。
     */
    private static final String KEKKA_OK = "0";

    /**
     * 結果が異常の場合に出力する文字列です。
     */
    private static final String KEKKA_NG = "1";

    // CWK2-0083 SP 追加開始
    /**
     * 結果が要求中の場合に出力する文字列です。
     */
    private static final String KEKKA_REQ = "2";
    // CWK2-0083 SP 追加終了

    /**
     * 画面出力できる運転状態の最大桁数です。
     */
    private static final int DSP_UNTENJYOTAI_SIZE = 7;

    /**
     * ユーザーIDです。
     */
    private String userId = "";

    /**
     * 監視装置IDです。
     */
    private String sotiId = "";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconOpeStatGetBC.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンポネントコンテキスト
     */
    public MACSAirconOpeStatGetBC(BusinessComponentContext context) {

        super(context);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ReqMACSAirconOpeStatGetParamBO reqBO =
            (ReqMACSAirconOpeStatGetParamBO)
            context.get(ReqMACSAirconOpeStatGetParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態取得処理（開始）");
            MHH.debug(reqBO.toString());
        }
    }


    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ReplyMACSAirconOpeStatGetParamBO replyBO =
            (ReplyMACSAirconOpeStatGetParamBO)
            context.get(ReplyMACSAirconOpeStatGetParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態取得処理（終了）");
            MHH.debug(replyBO.toString());
        }
    }


    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // DBコネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // 共通パラメータ（要求）
        AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO =
            (AbstractMACSAirconRemoteCtrlComponentReqParamBO)
            context.get(ReqMACSAirconOpeStatGetParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO =
           (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
           context.get(ReplyMACSAirconOpeStatGetParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconOpeStatGetParamBO reqBO =
            (ReqMACSAirconOpeStatGetParamBO)
            context.get(ReqMACSAirconOpeStatGetParamBO.PARAM_KEY);
        // 個別パラメータ（応答）
        ReplyMACSAirconOpeStatGetParamBO replyBO =
            (ReplyMACSAirconOpeStatGetParamBO)
            context.get(ReplyMACSAirconOpeStatGetParamBO.PARAM_KEY);

        // CWK2-0083 SP 追加開始
        ReplyMACSAirconScrInitDispParamBO macsAirconScrInitDispParamBO =
            (ReplyMACSAirconScrInitDispParamBO)
            context.get(ReplyMACSAirconScrInitDispParamBO.PARAM_KEY);
        // CWK2-0083 SP 追加終了

        // ユーザID
        userId = reqCommonBO.getUserId();
        // 監視装置ID
        sotiId = reqBO.getSotiId();
        // 運転状態グループID
        long untngId = reqBO.getUntngId();

        // 運転状態情報項目(試験項目)の取得格納オブジェクト
        OpeStatInfoItemGetBO opeStatInfoItemGetBO = new OpeStatInfoItemGetBO();
        // 監視装置ID
        opeStatInfoItemGetBO.setSotiId(sotiId);

        try {
            /*
             * 運転状態情報項目(試験項目)の取得 ⇒ 設定
             */
            this.setOpeStatInfoItem(conn, opeStatInfoItemGetBO, replyBO);
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        try {
            /*
             * 運転状態情報の存在チェック
             */
            List list = this.getTimeInfo(conn, untngId);
            if (list.size() > 0) {
                // チェック結果“存在あり”の場合

                // 時計情報の取得
                HashMap map = (HashMap)list.get(0);
                Timestamp time = (Timestamp)map.get("A_TIME");

                /*
                 * 対象運転状態情報の取得 ⇒ 設定
                 */
                this.setTargetOpeStatInfo(conn, untngId, time, replyBO);

            }
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        try {
            /*
             * 運転状態複数採取中のチェック
             */
            this.checkOpeStatInfoPluralGet(conn, replyBO);
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // ＭＡＣＳ空調遠隔制御結果の取得格納オブジェクト
        MACSAirconRemoteCtrlResultGetBO macsAirconRemoteCtrlResultGetBO
                = new MACSAirconRemoteCtrlResultGetBO();
        // 監視装置ID
        macsAirconRemoteCtrlResultGetBO.setSotiId(reqBO.getSotiId());
        // 制御区分（シリアルMACS）
        macsAirconRemoteCtrlResultGetBO.setContlKbn(ContlKbnCdConstants.SERIAL_MACS);

        try {
            /*
             * ＭＡＣＳ空調遠隔制御結果の取得 ⇒ 設定
             */
        // CWK2-0083 SP 修正開始
//          this.setMACSAirconRemoteCtrlResult(conn,
//                          macsAirconRemoteCtrlResultGetBO, replyCommonBO, replyBO);
            this.setMACSAirconRemoteCtrlResult(conn,
                            macsAirconRemoteCtrlResultGetBO, replyCommonBO, replyBO,
                            macsAirconScrInitDispParamBO);
        // CWK2-0083 SP 修正終了
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 共通パラメータ（応答）に処理結果"正常"を設定
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
    }


    /**
     * <p>[概 要] 運転状態情報項目(試験項目)を設定します。</p>
     * <p>[詳 細] 運転状態情報項目(試験項目)を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBO 運転状態情報項目(試験項目)の取得格納オブジェクト
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setOpeStatInfoItem(DBConnection conn,
            OpeStatInfoItemGetBO reqBO, ReplyMACSAirconOpeStatGetParamBO replyBO)
            throws SQLException {

        // 運転状態情報項目(試験項目)の取得
        OpeStatInfoItemGetDAO dao = new OpeStatInfoItemGetDAO(userId);
        List list = (List) dao.select(conn, reqBO);
        int recordCnt = list.size();
        if (recordCnt == 0) {
            // 該当データ０件の場合
            replyBO.setOpeStatKomokuKekka(IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_NASHI);

        } else if (recordCnt == 1) {
            reqBO = (OpeStatInfoItemGetBO) list.get(0);

            // 該当データ１件の場合
            replyBO.setOpeStatKomokuKekka(IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI);
            replyBO.setSknkomokuNm(reqBO.getSknkomokuNm());
            replyBO.setShoriNo(reqBO.getShoriNo());

        } else if (recordCnt >= 2) {
            // 該当データ２件以上の場合
            replyBO.setOpeStatKomokuKekka(IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI);

        }
    }


    /**
     * <p>[概 要] 運転状態の時計情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param untngId 運転状態グループID
     * @return 時計情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List getTimeInfo(DBConnection conn, long untngId) throws SQLException {

        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_TIME");
        // 検索条件
        where.longColumn("A_UNTNG_ID").equal(untngId);
        where.intColumn("A_KIZOKU_FLG").equal(KizokuFlgConstants.FLAG_OFF);

        // 処理実行
        List list = (List) SimpleSQLExecuter.select(conn, "E_OPE", selClause, where, hintClauseSel);

        return list;
    }


    /**
     * <p>[概 要] 対象運転状態情報を設定します。</p>
     * <p>[詳 細] 対象運転状態情報を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param untngId 運転状態グループID
     * @param time 時計情報
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setTargetOpeStatInfo(DBConnection conn, long untngId, Timestamp time,
            ReplyMACSAirconOpeStatGetParamBO replyBO)
            throws SQLException, BusinessComponentException {

        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause orderClause = new OrderByClause();

        // ヒント句の設定
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_ERROR_CD");
        selClause.column("A_SOUCHI_NO");
        selClause.column("A_OPE2");
        // 検索条件
        where.longColumn("A_UNTNG_ID").equal(untngId);
        where.timestampColumn("A_TIME").lessThanEqual(time);
        // ソート条件
        orderClause.column("A_UNTN_ID").asc();

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_OPE", selClause, where, orderClause, hintClauseSel).iterator();

        int untnKekka = NullValueConstants.INT_NULL;
        List detailNodeList = new ArrayList();
        while (it.hasNext()) {
            HashMap opeData = (HashMap) it.next();

            // エラーCD
            if (((String) opeData.get("A_ERROR_CD")).equals(ErrorCdConstants.NORMAL)) {
                // エラーCDが正常の場合
                untnKekka = IOpeStatGetInfo.UNTNKEKKA_NORMAL;
                // <Detail>ノードリストに運転状態情報２(XML文字列)の<Detail>ノードを設定
                // CWK2-0175MA 修正開始
                //setDetailNode((String)opeData.get("A_SOUCHI_NO"), (String)opeData.get("A_OPE2"), detailNodeList);
                Clob ope2 = (Clob)opeData.get("A_OPE2");
                if (MHH.isDebug()) {
                    MHH.debug("運転状態情報２(XML文字列)：" + ope2.getSubString(1, (int)ope2.length()));
                }
                setDetailNode((String)opeData.get("A_SOUCHI_NO"),
                        ope2.getSubString(1, (int)ope2.length()), detailNodeList);
                // CWK2-0175MA 修正終了

            } else if (opeData.get("A_ERROR_CD") != null
                    && !"".equals(opeData.get("A_ERROR_CD"))
                    && replyBO.getUntnJyokyo() == null) {

                try {
                    // エラーＣＤの設定
                    String strErrCd = (String)opeData.get("A_ERROR_CD");
                    // CWK2-0064 SI4 修正開始
//                  int intErrCd = Integer.parseInt(strErrCd);
                    // CWK2-0064 SI4 修正終了

                    selClause = new SelectClause();
                    where = new WhereClause();
                    hintClauseSel = new HintClause();
                    // ヒント句の設定
                    hintClauseSel.setComment(HINT_SEL);
                    // 項目
                    selClause.column("A_MESSAGE_NYU");
                    // 検索条件
                    where.stringColumn("A_ERROR_CD").equal(strErrCd);
                    // 処理実行
                    Iterator msgIt = SimpleSQLExecuter.select(conn,
                            "E_ERROR", selClause, where, hintClauseSel).iterator();

                    if (msgIt.hasNext()) {
                        HashMap errData = (HashMap) msgIt.next();
                        // CWK2-0064 SI4 修正開始
//                      if (intErrCd < Integer.parseInt(ErrorCdConstants.MURE_RES_NONE)) {
                        if (strErrCd.compareTo(ErrorCdConstants.MURE_RES_NONE) < 0) {
                        // CWK2-0064 SI4 修正終了
                            // エラーＣＤが9002未満の場合
                            replyBO.setUntnJyokyo(REQUEST_EQUIPCTRL_WARNING);
                            replyBO.setUntnJyokyoMsg(
                                    MessageHandlerUtil.getMessage(REQUEST_EQUIPCTRL_WARNING,
                                    new String[]{(String)errData.get("A_MESSAGE_NYU")}));
                        } else {
                            // エラーＣＤ9002以上の場合
                            replyBO.setUntnJyokyo(CTRL_WARNING);
                            replyBO.setUntnJyokyoMsg(
                                    MessageHandlerUtil.getMessage(CTRL_WARNING,
                                    new String[]{(String)errData.get("A_MESSAGE_NYU")}));
                        }
                    }
                } catch (NumberFormatException e) {
                    // 何もしない
                }
            }
        }

        // 運転状態リストを取得
        List unitOpeStatList = getUnitOpeStatList(detailNodeList, replyBO, conn);

        // 運転状態取得結果
        if (untnKekka != IOpeStatGetInfo.UNTNKEKKA_NORMAL) {
            // 運転状態取得結果が正常以外の場合 ⇒ 異常を設定
            untnKekka = IOpeStatGetInfo.UNTNKEKKA_ERROR;
        }
        replyBO.setUntnKekka(untnKekka);

        // 運転状態情報グループ
        List list = new ArrayList();
        for (int i = 0; i < unitOpeStatList.size(); i++) {
            String[] unitOpeStat = (String[]) unitOpeStatList.get(i);

            // 運転状態情報グループの生成
            OpeStatGetGroup group = new OpeStatGetGroup();
            // ユニット番号
            group.setUnitNo(unitOpeStat[0]);
            // ユニット名
            group.setUnit(unitOpeStat[1]);
            // 運転状態項目CD
            group.setUntenJyotaiKomokuCd(unitOpeStat[2]);
            // 運転状態項目CD
            group.setUntenJyotai(unitOpeStat[3]);
            // L型装置フラグ
            group.setLTypeSotiFlg(Integer.parseInt(unitOpeStat[4]));
            // 予備ゾーン番号
            group.setZoneNo(unitOpeStat[5]);

            list.add(group);
        }

        replyBO.setOpeStatGetGroupNum(list.size());
        replyBO.setOpeStatGetGroup((OpeStatGetGroup[]) list.toArray(new OpeStatGetGroup[0]));
    }


    /**
     * <p>[概 要] 表示用運転状態情報を返します。</p>
     * <p>[詳 細] 運転状態名称と、汎用コードマスタから取得した運転状態情報リストをマッチングし、
     *            コード値(運転状態項目CD)、コード名称(表示運転状態)を返します。</p>
     * <p>[備 考] 汎用コードマスタからの運転状態情報名称が運転状態名称に対して前方一致するものを取得する。
     *            運転状態情報名称の文字列長が指定された桁数より長い場合は切り捨てて返す。</p>
     * @param conn DBConnectionオブジェクト
     * @param opeStat 運転状態
     * @param untenJyotai 汎用コードマスタ運転状態情報リスト{[運転状態CD1, 検索用運転状態1, 表示用運転状態1], [運転状態CD2, 検索用運転状態2, 表示用運転状態2]・・・}
     * @param inUntenData 運転情報1件データ配列(全角スペース区切)
     * @param replyBO 個別パラメータ（応答）
     * @return dispOpeStatInfo 表示運転状態情報([0]=運転状態項目CD、[1]=表示運転状態)
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String[] getDispOpeStatInfo(DBConnection conn, String opeStat, List untenJyotai,
            String inUntenData, ReplyMACSAirconOpeStatGetParamBO replyBO) throws SQLException {

        // 表示運転状態情報の生成
        String[] dispOpeStatInfo = new String[2];

        for (int i = 0; i < untenJyotai.size(); i++) {
            String compUntenJyotaiNm = (String)((List)untenJyotai.get(i)).get(1);
            // CWK2-0417 PT 修正開始
            //if (opeStat != null && opeStat.indexOf(compUntenJyotaiNm) >= 0) {
            if (opeStat != null && opeStat.trim().equals(compUntenJyotaiNm.trim())) {
            // CWK2-0417 PT 修正終了
                dispOpeStatInfo[0] = (String)((List)untenJyotai.get(i)).get(0);
                dispOpeStatInfo[1] = (String)((List)untenJyotai.get(i)).get(2);
                return dispOpeStatInfo;
            }
        }
        dispOpeStatInfo[0] = "0";
        if (opeStat != null && opeStat.length() > DSP_UNTENJYOTAI_SIZE) {
            opeStat = opeStat.substring(0, DSP_UNTENJYOTAI_SIZE);
        }
        dispOpeStatInfo[1] = opeStat;
        return dispOpeStatInfo;
    }


    /**
     * <p>[概 要] 運転状態複数採取中のチェックをします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void checkOpeStatInfoPluralGet(DBConnection conn,
            ReplyMACSAirconOpeStatGetParamBO replyBO)
            throws SQLException {

        HintClause hintClauseSel = new HintClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        hintClauseSel.setComment(HINT_SEL);

        // 検索条件
        where.stringColumn("A_SOTI_ID").equal(sotiId);

        // 処理実行
        int count = SimpleSQLExecuter.selectCount(conn, "E_UNTENGROUP", where, hintClauseSel);
        if (count > 1) {
            replyBO.setUntnJyokyo(OPESTAT_PLURALGET_MESSAGE);
        }
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調遠隔制御結果を設定します。</p>
     * <p>[詳 細] ＭＡＣＳ空調遠隔制御結果を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBO 運転状態取得の取得格納オブジェクト
     * @param replyCommonBO 共通パラメータ（応答）
     * @param replyBO 個別パラメータ（応答）
     * @param paramBO 画面初期表示処理（応答）パラメータ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setMACSAirconRemoteCtrlResult(DBConnection conn,
            MACSAirconRemoteCtrlResultGetBO reqBO,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO,
            // CWK2-0083 SP 修正開始
//          ReplyMACSAirconOpeStatGetParamBO replyBO)
            ReplyMACSAirconOpeStatGetParamBO replyBO,
            ReplyMACSAirconScrInitDispParamBO paramBO)
            // CWK2-0083 SP 修正終了
            throws SQLException {

        // ＭＡＣＳ空調遠隔制御結果の取得
        MACSAirconRemoteCtrlResultGetDAO dao
                = new MACSAirconRemoteCtrlResultGetDAO(userId);
        List resultList = (List) dao.select(conn, reqBO);

        // 取得件数
        if (resultList.size() > 0) {
            List groupList = new ArrayList();

            String unitNo = "  ";
            for (int i = 0; i < resultList.size(); i++) {
                MACSAirconRemoteCtrlResultGetBO result
                        = (MACSAirconRemoteCtrlResultGetBO) resultList.get(i);

                // 同一ユニット番号の場合は処理を行わない
                if (!unitNo.equals(result.getUnitNo())) {

                    // エラーコード
                    if (result.getErrorCd() != null) {
                        // エラーCDが設定されている場合
                        MACSAirconCtrlOpeStatRsltGroup group = new MACSAirconCtrlOpeStatRsltGroup();

                        // ゾーン番号
                        group.setZoneNo(result.getZoneNo());
                        // ユニット番号
                        group.setUnitNo(result.getUnitNo());
                        // 結果
                        if (result.getErrorCd().equals(ErrorCdConstants.NORMAL)) {
                            // エラーコード（正常）の場合
                            group.setKekka(KEKKA_OK);
                        } else {
                            // 上記以外の場合
                            group.setKekka(KEKKA_NG);
                        }
                        groupList.add(group);
                    }
                    unitNo = result.getUnitNo();
                }
            }

            // MACS空調制御結果情報
            replyBO.setMacsAirconCtrlOpeStatRsltGroup((MACSAirconCtrlOpeStatRsltGroup[])
                    groupList.toArray(new MACSAirconCtrlOpeStatRsltGroup[0]));
            // MACS空調制御結果情報繰り返し数
            replyBO.setMacsAirconCtrlOpeStatRsltGroupNum(groupList.size());
        }

        // CWK2-0083 SP 追加開始
        CtrlReqStatGroup[] paramGroup = paramBO.getCtrlReqStatGroup();

        if (paramGroup != null) {

            List groupList = new ArrayList();

            if (replyBO.getMacsAirconCtrlOpeStatRsltGroup() != null) {
                for (int cnt = 0; cnt < replyBO.getMacsAirconCtrlOpeStatRsltGroupNum(); cnt++) {
                    groupList.add(replyBO.getMacsAirconCtrlOpeStatRsltGroup()[cnt]);
                }
            }

            for (int i = 0; i < paramGroup.length; i++) {

                //CWK2-0174PT2 追加開始
                MACSAirconCtrlOpeStatRsltGroup group = new MACSAirconCtrlOpeStatRsltGroup();
                //CWK2-0174PT2 追加終了

                // 制御区分がシリアルＭＡＣＳの場合
                if (paramGroup[i].getContlKbn() == ContlKbnCdConstants.SERIAL_MACS) {

                    boolean extFlg = false;

                    //CWK2-0174PT2 削除開始
//                    MACSAirconCtrlOpeStatRsltGroup group = new MACSAirconCtrlOpeStatRsltGroup();
                    //CWK2-0174PT2 削除終了

                    // ゾーン番号
                    group.setZoneNo(paramGroup[i].getZoneNo());
                    // ユニット番号
                    group.setUnitNo(paramGroup[i].getUnitNo());
                    // 結果
                    group.setKekka(KEKKA_REQ);

                    for (int j = 0; j < groupList.size(); j++) {

                        String zoneNo = ((MACSAirconCtrlOpeStatRsltGroup)groupList.get(j)).getZoneNo();
                        String unitNo = ((MACSAirconCtrlOpeStatRsltGroup)groupList.get(j)).getUnitNo();

                        if (zoneNo.equals(group.getZoneNo())
                            && unitNo.equals(group.getUnitNo())) {

                            // 結果
                            ((MACSAirconCtrlOpeStatRsltGroup)groupList.get(j)).setKekka(KEKKA_REQ);
                            extFlg = true;
                            break;
                        }
                    }

                    if (!extFlg) {
                        groupList.add(group);
                    }
                }
                //CWK2-0174PT2 追加開始
                group.setCtrlReqStatFlg(paramBO.getCtrlReqStatFlg());
                //CWK2-0174PT2 追加終了
            }

            // MACS空調制御結果情報
            replyBO.setMacsAirconCtrlOpeStatRsltGroup((MACSAirconCtrlOpeStatRsltGroup[])
                    groupList.toArray(new MACSAirconCtrlOpeStatRsltGroup[0]));
            // MACS空調制御結果情報繰り返し数
            replyBO.setMacsAirconCtrlOpeStatRsltGroupNum(groupList.size());
        }
        // CWK2-0083 SP 追加終了
    }


    /**
     * <p>[概 要] リストにDetailノードを設定します。</p>
     * <p>[詳 細] 運転状態２(XML文字列)よりDetailノードを取り出し、リストに設定します。
     *            装置番号をゾーン番号に設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param souchiNo 装置番号
     * @param xmlStr XML文字列
     * @param detailNodeList Detailノードリスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setDetailNode(String souchiNo, String xmlStr, List detailNodeList)
            throws BusinessComponentException {

        try {
            // 運転状態情報２をドキュメント化
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = dbf.newDocumentBuilder();
            StringReader stringReader = new StringReader(xmlStr);
            InputSource inputSource = new InputSource(stringReader);
            inputSource.setEncoding(ENCODE_XML);
            Document document = documentBuilder.parse(inputSource);
            if (stringReader != null) {
                stringReader.close();
            }

            // <OperationInf>ノード
            Node nodeInf = document.getFirstChild();
            // <Form>ノード
            NodeList formList = nodeInf.getChildNodes();
            for (int i = 0; i < formList.getLength(); i++) {
                Node formNode = formList.item(i);
                String noAttr = ((Element) formNode).getAttribute("No");
                if (noAttr.equals("4")) {
                    // （形式４）の場合
                    // <Detail>ノード
                    NodeList detailList = formNode.getChildNodes();
                    for (int j = 0; j < detailList.getLength(); j++) {
                        Node detailNode = detailList.item(j);
                        // 運転状態
                        Node nodeValue = detailNode.getFirstChild();
                        String[] detailStr = new String[]{"", ""};
                        if (nodeValue != null) {
                            if (souchiNo != null) {
                                detailStr[0] = souchiNo.trim();
                            }
                            detailStr[1] = nodeValue.getNodeValue();
                        }
                        detailNodeList.add(detailStr);
                    }
                }
            }
        } catch (Exception e) {
            // 業務ロジック実行エラー
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] ユニット運転状態リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detailNodeList Detailノードリスト
     * @param replyBO 個別パラメータ（応答）
     * @param conn DBConnectionオブジェクト
     * @return ユニット運転状態([0]=ユニット番号、[1]=ユニット名、[2]=運転状態項目CD、
     * [3]=表示運転状態、[4]=L型装置フラグ、[5]予備ゾーン番号)のリスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private List getUnitOpeStatList(List detailNodeList, ReplyMACSAirconOpeStatGetParamBO replyBO,
            DBConnection conn) throws BusinessComponentException {

        List unitOpeStatList = new ArrayList();
        try {
            int i = 0;
            String[] opeStatStr1 = null;  // 運転状態情報1件目(変換前)
            String[] opeStatStr2 = null;  // 運転状態情報2件目(変換前)
            String[] record1 = null;      // 運転状態情報1件目(固定フォーマット変換後)
            String[] record2 = null;      // 運転状態情報2件目(固定フォーマット変換後)
            // 運転状態名称リストを取得
            List untenNmList = getUntenNmList(conn);

            while (i < detailNodeList.size() || record1 != null || record2 != null) {
                // レコード１
                if (i < detailNodeList.size() && record1 == null) {
                    // 未取得の場合
                    // 運転状態情報を取得
                    opeStatStr1 = (String[]) detailNodeList.get(i++);
                    record1 = formatUntenData(conn, opeStatStr1[1], untenNmList, replyBO);
                }
                // レコード２
                if (i < detailNodeList.size()) {
                    // 次のレコードがある場合
                    opeStatStr2 = (String[]) detailNodeList.get(i++);
                    record2 = formatUntenData(conn, opeStatStr2[1], untenNmList, replyBO);
                }

                // レコード１
                if (record1 != null && record1[0].equals("Ｎｏ") && record1.length == 3 && record1[1] != null
                        && !record1[1].equals("") && InputChecker.numericCheck(toByteChar(record1[1]))) {
                    // 第１項目が（Ｎｏ）の場合
                    String[] unitOpeStat = new String[6];
                    // ユニット番号編集
                    String unitNo = record1[1];
                    unitNo = toByteChar(unitNo);
                    unitNo = StringUtil.leftPadding(unitNo, "0", 2);
                    unitOpeStat[0] = unitNo;

                    if (record2 != null && record2.length == 1 && !record2[0].equals("Ｎｏ")) {
                        // 項目数が１の場合
                        // Ｌ型装置
                        // ユニット名
                        // CWK2-0095 PT2 修正開始
//                      String unitNm = record1[0] + PERIOD_ZEN + record1[1];
//                      unitNm = unitNm + SPACE_ZEN + A_CYCLE + SPACE_ZEN + B_CYCLE;
//                      unitOpeStat[1] = unitNm;
                        StringBuffer unitNm = new StringBuffer();
                        unitNm.append(record1[0]);
                        unitNm.append(PERIOD_ZEN);
                        if (Integer.parseInt(record1[1]) < 10) {
                            unitNm.append(SPACE_ZEN);
                        }
                        unitNm.append(record1[1]);
                        unitNm.append(SPACE_ZEN);
                        unitNm.append(A_CYCLE);
                        unitNm.append(SPACE_ZEN);
                        unitNm.append(B_CYCLE);
                        unitOpeStat[1] = unitNm.toString();
                        // CWK2-0095 PT2 修正終了
                        // 表示運転状態情報
                        String opeStat1 = record1[2];
                        String[] dispOpeStatInfo1 =
                            getDispOpeStatInfo(conn, opeStat1, untenNmList, opeStatStr1[1], replyBO);

                        // CWK2-0417 PT 追加開始
                        if (MHH.isDebug()) {
                            MHH.debug("表示運転状態情報[" + unitNo + ":1]:[0]=" + dispOpeStatInfo1[0]
                                    + ",[1]=" + dispOpeStatInfo1[1]);
                        }
                        // レコード１の表示運転状態情報が取得できない場合
                        if (dispOpeStatInfo1[0].equals("0")) {
                            // レコード１、２ともにユニット運転状態リストに追加せず
                            // 次のDetailノードリストの処理を行う
                            record1 = null;
                            opeStatStr1 = null;
                            record2 = null;
                            opeStatStr2 = null;
                            continue;
                        }
                        // CWK2-0417 PT 追加終了

                        String opeStat2 = record2[0];
                        String[] dispOpeStatInfo2 =
                            getDispOpeStatInfo(conn, opeStat2, untenNmList, opeStatStr2[1], replyBO);

                        // CWK2-0417 PT 修正開始
                        if (MHH.isDebug()) {
                            MHH.debug("表示運転状態情報[" + unitNo + ":2]:[0]=" + dispOpeStatInfo2[0]
                                    + ",[1]=" + dispOpeStatInfo2[1]);
                        }
                        // レコード２の表示運転状態情報が取得できない場合
                        if (dispOpeStatInfo2[0].equals("0")) {
                            // レコード２をユニット運転状態リストに含めず、
                            // レコード１をＬ型装置として扱わない
                            // ユニット名を修正
                            // CWK2-0095 PT2 修正開始
//                          unitNm = record1[0] + PERIOD_ZEN + record1[1];
//                          unitOpeStat[1] = unitNm;
                            unitNm.append(record1[0]);
                            unitNm.append(PERIOD_ZEN);
                            unitNm.append(record1[1]);
                            unitOpeStat[1] = unitNm.toString();
                            // CWK2-0095 PT2 修正終了
                            // 表示運転状態情報
                            unitOpeStat[3] = dispOpeStatInfo1[1];
                            // 運転状態項目CD
                            unitOpeStat[2] = dispOpeStatInfo1[0];
                            // L型装置識別フラグ編集
                            unitOpeStat[4] = Integer.toString(OpeStatGetGroup.LTYPESOTIFLG_OFF);
                        } else {
                            // レコード２をユニット運転状態リストに含める
                            // 表示運転状態情報
                            unitOpeStat[3] = dispOpeStatInfo1[1] + SPACE_ZEN + dispOpeStatInfo2[1];
                            // 運転状態項目CD（Ｌ型は未設定）
                            unitOpeStat[2] = null;
                            // L型装置識別フラグ
                            unitOpeStat[4] = Integer.toString(OpeStatGetGroup.LTYPESOTIFLG_ON);
                        }
                        // CWK2-0417 PT 修正終了

                        // 予備ゾーン番号
                        unitOpeStat[5] = opeStatStr1[0];

                        unitOpeStatList.add(unitOpeStat);
                        record1 = null;
                        opeStatStr1 = null;
                        record2 = null;
                        opeStatStr2 = null;
                    } else {
                        // 上記以外の場合
                        // Ｌ型装置以外
                        // ユニット名編集
                        // CWK2-0095 PT2 修正開始
//                      String unitNm = record1[0] + PERIOD_ZEN + record1[1];
//                      unitOpeStat[1] = unitNm;
                        StringBuffer unitNm = new StringBuffer();
                        unitNm.append(record1[0]);
                        unitNm.append(PERIOD_ZEN);
                        if (Integer.parseInt(record1[1]) < 10) {
                            unitNm.append(SPACE_ZEN);
                        }
                        unitNm.append(record1[1]);
                        unitOpeStat[1] = unitNm.toString();
                        // CWK2-0095 PT2 修正終了
                        // 表示運転状態情報編集
                        String opeStat = record1[2];
                        String[] dispOpeStatInfo =
                            getDispOpeStatInfo(conn, opeStat, untenNmList, opeStatStr1[1], replyBO);

                        // CWK2-0417 PT 追加開始
                        if (MHH.isDebug()) {
                            MHH.debug("表示運転状態情報[" + unitNo + ":1]:[0]=" + dispOpeStatInfo[0]
                                    + ",[1]=" + dispOpeStatInfo[1]);
                        }
                        // レコード１の表示運転状態情報が取得できない場合
                        if (dispOpeStatInfo[0].equals("0")) {
                            // レコード１をユニット運転状態リストに追加せず
                            // 次のDetailノードリストの処理を行う
                            record1 = record2;
                            opeStatStr1 = opeStatStr2;
                            record2 = null;
                            opeStatStr2 = null;
                            continue;
                        }
                        // CWK2-0417 PT 追加終了

                        unitOpeStat[3] = dispOpeStatInfo[1];
                        // 運転状態項目CD
                        unitOpeStat[2] = dispOpeStatInfo[0];
                        // L型装置識別フラグ編集
                        unitOpeStat[4] = Integer.toString(OpeStatGetGroup.LTYPESOTIFLG_OFF);
                        // 予備ゾーン番号
                        unitOpeStat[5] = opeStatStr1[0];

                        unitOpeStatList.add(unitOpeStat);
                        record1 = record2;
                        opeStatStr1 = opeStatStr2;
                        record2 = null;
                        opeStatStr2 = null;
                    }
                } else {
                    if (opeStatStr1 != null) {
                        record1 = record2;
                        opeStatStr1 = opeStatStr2;
                        record2 = null;
                        opeStatStr2 = null;
                    }
                }
                record2 = null;
                opeStatStr2 = null;
            }
        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 「表示できない形式を受信しました」を設定
        if (unitOpeStatList.size() == 0 && detailNodeList.size() > 0) {
            if (replyBO.getUntnJyokyo() == null) {
                replyBO.setUntnJyokyo(OPESTAT_INVALID_MESSAGE);
            }
        }
        return unitOpeStatList;
    }

    /**
     * <p>[概 要] 汎用コードマスタから運転状態情報リストを取得して返します。</p>
     * <p>[詳 細] 運転状態CDの降順に値を設定します。</P>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @return 汎用コードマスタ運転状態情報リスト{[運転状態CD1, 検索用名称1, 表示用名称1], [運転状態CD2, 検索用名称2, 表示用名称2]・・・}
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List getUntenNmList(DBConnection conn) throws SQLException {

        // 汎用コードマスタから運転状態情報リストを検索する
        // 表示運転状態情報の生成
        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        WhereClause where = new WhereClause();
        // ヒント句の設定
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_CODE_PROP");       // 運転状態ＣＤ
        selClause.column("A_CODE_PROP1");      // 検索用名称
        selClause.column("A_CODE_PROP_NM");    // 表示用名称
        // 検索条件
        where.stringColumn("A_MULTCODE_ID").equal(MultipurpCodeManager.OPE_STAT_ITEM);
        // ソート順
        // CWK2-0417 PT 修正開始
        //ordClause.column("A_CODE_PROP").desc();
        ordClause.column("A_HYOUJI_NO").desc();
        // CWK2-0417 PT 修正終了
        // 処理実行
        Iterator multipurpIt = SimpleSQLExecuter.select(conn, "E_MULTIPURP_CODE",
                        selClause, where, ordClause, hintClauseSel).iterator();

        // 検索結果をリストに編集
        ArrayList result = new ArrayList();
        while (multipurpIt.hasNext()) {
            ArrayList subArray = new ArrayList();
            HashMap multipurpData = (HashMap) multipurpIt.next();
            subArray.add(multipurpData.get("A_CODE_PROP"));
            subArray.add(multipurpData.get("A_CODE_PROP1"));
            subArray.add(multipurpData.get("A_CODE_PROP_NM"));
            result.add(subArray);
        }
        return result;
    }

    /**
     * <p>[概 要] 指定された番号の運転状態情報をフォーマットに編集して返します。</p>
     * <p>[詳 細] 以下の文字列配列を返します。<BR>
     *            通常      ："Ｎｏ"、"(ユニット番号)"、"(運転状態名称)"<BR>
     *            Ｌ型２件目："(運転状態名称)"<BR>
     *            該当なし　："(IN運転情報配列の先頭1単語)"</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param inUntenData 運転情報1件データ配列(全角スペース区切)
     * @param untenJyotai 汎用コードマスタから取得した運転状態情報リスト
     * @param replyBO 個別パラメータ（応答）
     * @return 運転状態情報データ(編集後)
     */
    private String[] formatUntenData(DBConnection conn, String inUntenData, List untenJyotai,
            ReplyMACSAirconOpeStatGetParamBO replyBO) {

        String[] result = null;
        String strNo = null;
        String unitNo = null;
        //CWK2-0177PT2 追加開始
        String untenChar = null;
        inUntenData = StringUtil.replace(inUntenData, SPACE_ZEN, SPACE_HAN).trim();
        //CWK2-0177PT2 追加終了

        //CWK2-0177PT2 修正開始
//        // 運転状態情報内の"Ｎｏ"を検索し、
//        // "Ｎｏ"，"(ユニット番号)"を取得します
//        int indexNo = inUntenData.indexOf("Ｎｏ");
//        if (indexNo >= 0) {
//            strNo = "Ｎｏ";
//            unitNo = inUntenData.substring(indexNo + 2, indexNo + 4);
//            unitNo = StringUtil.replace(unitNo, SPACE_ZEN, SPACE_HAN).trim();
//        }
//        // 取得した運転状態情報名称リストの名称と
//        // 運転状態情報の内容が一致(部分一致も可)するものを探します
//        String hanUntenData = StringUtil.replace(untenChar, SPACE_ZEN, SPACE_HAN);
//        String[] wkUntenData = hanUntenData.trim().split(SPACE_HAN);
//        for (int i = 0; i < untenJyotai.size(); i++) {
//            String untenJyotaiNm = (String)((ArrayList)untenJyotai.get(i)).get(1);
//            for (int j = 0; j < wkUntenData.length; j++) {
//                if (wkUntenData[j].indexOf(untenJyotaiNm) >= 0) {
//
//                    // 運転状態が取得できた場合
//                    if (strNo != null) {
//                        // Ｎｏを取得できた場合（通常パターン）
//                        result = new String[]{strNo, unitNo, wkUntenData[j]};
//                    } else {
//                        // Ｎｏを取得できない場合（Ｌ型２件目パターン）
//                        result = new String[]{wkUntenData[j]};
//                    }
//                    return result;
//
//                }
//            }
//        }
        // 運転状態情報内の"Ｎｏ"を検索し、
        // "Ｎｏ"，"(ユニット番号)"を取得します
        int indexNo = inUntenData.indexOf("Ｎｏ");
        if (indexNo >= 0) {
            strNo = "Ｎｏ";
            unitNo = inUntenData.substring(indexNo + 2);
            unitNo = StringUtil.replace(unitNo, SPACE_ZEN, SPACE_HAN).trim();
            String[] wkUnitData = unitNo.trim().split(SPACE_HAN);
            unitNo = wkUnitData[0];

            int indexNo2 = inUntenData.indexOf(unitNo);
            if (inUntenData.indexOf(unitNo) >= 0) {
                untenChar = inUntenData.substring(indexNo2 + 2);
                untenChar = StringUtil.replace(untenChar, SPACE_ZEN, SPACE_HAN).trim();
            }
        } else {
            untenChar = StringUtil.replace(inUntenData, SPACE_ZEN, SPACE_HAN).trim();
        }

        String hanUntenData = StringUtil.replace(untenChar, SPACE_ZEN, SPACE_HAN);
        String[] wkUntenData = hanUntenData.trim().split(SPACE_HAN);
        for (int i = 0; i < untenJyotai.size(); i++) {
            String untenJyotaiNm = (String)((ArrayList)untenJyotai.get(i)).get(1);
            if (wkUntenData[0].equals(untenJyotaiNm)) {

                // 運転状態が取得できた場合
                if (strNo != null) {
                    // Ｎｏを取得できた場合（通常パターン）
                    result = new String[]{strNo, unitNo, wkUntenData[0]};
                } else {
                    // Ｎｏを取得できない場合（Ｌ型２件目パターン）
                    result = new String[]{wkUntenData[0]};
                }
                return result;
            }
        }
        //CWK2-0177PT2 修正終了

        if (MHH.isDebug()) {
            MHH.debug("運転状態情報のフォーマットに該当しませんでした。");
        }
        // 該当なしの場合はnullを返す
        return result;
    }

    /**
     * <p>[概 要] 指定された文字列の全角文字を半角文字にした文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param multiByteChar 指定された文字列
     * @return 全角文字を半角文字にした文字列
     */
    private String toByteChar(String multiByteChar) {

        if (multiByteChar != null) {
            int length = multiByteChar.length();
            char[] tmp = new char[length];
            for (int i = 0; i < length; i++) {
                if (!(Byte.MIN_VALUE <= multiByteChar.charAt(i) && multiByteChar.charAt(i) <= Byte.MAX_VALUE)) {
                    tmp[i] = (char) ((multiByteChar.charAt(i) - CHAR_OFFSET));
                } else {
                    tmp[i] = multiByteChar.charAt(i);
                }
            }
            return new String(tmp);
        }
        return null;
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     * @param opeStatStr 運転情報文字列
     */
    protected void writeWarningLog(String messageId, String opeStatStr) {

        int maxDspMsg = 50;
        // ログメッセージ用パラメータを準備
        if (opeStatStr != null && opeStatStr.length() > maxDspMsg) {
            opeStatStr = opeStatStr.substring(0, maxDspMsg);
        }
        String[] msgParam = new String[]{sotiId, opeStatStr};
        // 警告ログ出力
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(msgParam);
        logHelper.writeLog();
    }
}
/*
 * $Log: MACSAirconOpeStatGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
