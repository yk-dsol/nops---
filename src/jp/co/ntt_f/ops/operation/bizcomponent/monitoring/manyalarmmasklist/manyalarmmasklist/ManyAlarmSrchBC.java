package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListSelectReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListSelectRsltMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 多発警報マスク一覧検索コンポーネントです。</p>
 * <p>[詳 細] 多発警報マスク一覧検索を担うクラスです。各DAOクラスを呼び出し、検索結果を返します。</p>
 * <p>[備 考] 多発警報マスク一覧検索トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2006/08/23 CWK2-0083 FC2 対応。
 *            2017/01/10 故障票2505 対応。</p>
 * <p>Copyright(c) 2005, 2016 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/08/23 鈴木 加奈 CWK2-0083 FC2 メッセージ変更
 * @author 2017/01/10 李 恵真 故障票2505 対応
 */
final class ManyAlarmSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmSrchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報マスク一覧処理ビジネスコンポーネント";

    /**
     * ヒント句（検索）です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("ManyAlarmSrchBC");

    /**
     * エラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR_LOG = "LZ00108";

    /**
     * エラーメッセージＩＤ（パラメータの設定誤り）です。
     */
    private static final String PARAM_ERROR_LOG = "LZ00111";

    /**
     * エラーメッセージＩＤ（警報履歴が取得できない）です。
     */
    // CWK2-0083 FC2 修正行
    //private static final String KEIHOR_NODATA_LOG = "CA01010";
    private static final String KEIHOR_NODATA_LOG = "LA01010";

    /**
     * 監視装置で該当データ無しの時のメインの対象テーブル名です。
     */
    private static final String E_SOTI = "E_SOTI";

    /**
     * 簡易ＲＥで該当データ無しの時のメインの対象テーブル名です。
     */
    private static final String E_KANNIRE = "E_KANNIRE";

    /**
     * パラメータの設定誤りの時のメインの変数名です。
     */
    private static final String A_MB_FLG = "A_MB_FLG";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ManyAlarmSrchBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ManyAlarmSrchBC(BusinessComponentContext context) {
        super(context);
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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {

            // 要求電文の取得
            ManyAlarmMaskListSelectReqMsgBO req = (ManyAlarmMaskListSelectReqMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 結果電文を生成
            ManyAlarmMaskListSelectRsltMsgBO rslt = new ManyAlarmMaskListSelectRsltMsgBO(req);

            // 結果電文補助Hapクラスを生成 ビルランク用
            HashMap mapBlrank = new HashMap();

            // 結果電文補助Hapクラスを生成 発生復旧フラグ用
            HashMap mapHeHuFlg = new HashMap();

            // 多発警報設定取得
            List chatteringList = selectChattering(conn, req);

            if (chatteringList.size() > 0) {

                // ビルランク取得処理
                selectBillRank(conn, mapBlrank);

                // 発生復旧取得処理
                selectHeFu(conn, mapHeHuFlg);

                // 警報履歴取得
                List keihorGetList = selectKeihorGet(conn,
                        req,
                        chatteringList,
                        mapBlrank,
                        mapHeHuFlg);

                // 処理結果を結果電文へ格納
                rslt.setListManyAlarmMaskBO(keihorGetList);

            } else {

                // データなし
                rslt.setListManyAlarmMaskBO(new ArrayList());
            }

            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

        } catch (SQLException e) {

            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {

            throw e;
        } catch (Exception e) {

            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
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

    /**
     * <p>[概 要] 多発警報設定取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param req 要求電文オブジェクト格納オブジェクト
     * @return 多発警報設定データ
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private List selectChattering(
            DBConnection conn,
            ManyAlarmMaskListSelectReqMsgBO req)
    throws SQLException {

        // 多発警報設定取得のためのＤＢ検索オブジェクト
        InfoSrchChatteringBO infoSearchChatteringBO = new InfoSrchChatteringBO();

        // 多発警報設定取得パラメータ格納
        infoSearchChatteringBO.setTermId(req.getTermId());
        infoSearchChatteringBO.setOpcSbtCd(req.getOpcSbtCd());

        // 多発警報設定取得処理実行
        ChatteringGetDAO chatteringGetDAO = new ChatteringGetDAO(req.getUserId());
        return (List) chatteringGetDAO.select(conn, infoSearchChatteringBO);
    }

    /**
     * <p>[概 要] 警報履歴取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param lstChatter 多発警報設定検索結果オブジェクト
     * @param mapBlrank ビルランクHapオブジェクト格納オブジェクト
     * @param mapHeHuFlg 発生復旧Hapオブジェクト格納オブジェクト
     * @return 警報履歴データ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private List selectKeihorGet(
            DBConnection conn,
            ManyAlarmMaskListSelectReqMsgBO req,
            List lstChatter,
            HashMap mapBlrank,
            HashMap mapHeHuFlg)
    throws BusinessComponentException, SQLException {

        // 結果格納(返信)用Collection
        List list = new ArrayList();

        try {

            // 共通情報取得
            String userId = req.getUserId();
            // 画面への返信フラグ
            boolean bFlag = false;
            for (int i = 0; i < lstChatter.size(); i++) {

                // 画面への返信フラグをfalseに戻す
                bFlag = false;
                ManyAlarmMaskListBO maMaskListBO =  (ManyAlarmMaskListBO)lstChatter.get(i);

                // 警報履歴取得のためのＤＢ検索オブジェクト
                ManyAlarmMaskIFBO maMaskIFBO = new ManyAlarmMaskIFBO();

                // 警報履歴取得パラメータ格納
                // 警報内容ＣＤ
                maMaskIFBO.setKeihouCd(maMaskListBO.getKeihouCd());
                // 警報種別ＣＤ
                maMaskIFBO.setKeihousbtCd(maMaskListBO.getKeihousbtCd());
                // 警報識別ＣＤ
                maMaskIFBO.setKeihoSibtCd(maMaskListBO.getKeihoSibtCd());
                // 警報識別詳細ＣＤ
                maMaskIFBO.setKeihoSistCd(maMaskListBO.getKeihoSistCd());
                // 監視装置ＩＤ
                maMaskIFBO.setSotiId(maMaskListBO.getSotiId());
                // 東西ＯＰＣ識別ＣＤ
                maMaskIFBO.setOpcSbtCd(String.valueOf(req.getOpcSbtCd()));
                // 故障票2505 追加行
                // 警報発生・復旧日時
                maMaskIFBO.setKhafuDt(maMaskListBO.getKhafuDt());

                // 警報履歴取得処理実行
                KeihorGetDAO keihorGet = new KeihorGetDAO(userId);
                List keihorGetList = (List) keihorGet.select(conn, maMaskIFBO);

                // 警報履歴取得処理実行結果受け取り件数判定
                int keihorGetListCnt = keihorGetList.size();

                if (keihorGetListCnt < 1) {
                    // 警報履歴が取得できない場合、警告ログ出力し、取得行を返さない
                    writeWarningKeihorNoDataLog(KEIHOR_NODATA_LOG,
                            userId,
                            maMaskIFBO);
                } else {
                    // 警報履歴を取得する
                    ManyAlarmMaskListBO getMaMaskListBO = (ManyAlarmMaskListBO) keihorGetList.get(0);
                    // 装置情報格納用
                    ManyAlarmMaskListBO sotiListBO = null;
                    if (getMaMaskListBO.getMbFlg() == MbFlgConstants.M) {
                        // Ｍ系なので監視装置取得処理実行
                        ESotiGetDAO sotiGet = new ESotiGetDAO(userId);
                        List sotiGetList = (List) sotiGet.select(conn, maMaskIFBO);
                        // 監視装置取得処理実行結果受け取り件数判定
                        if (sotiGetList.size() > 0) {
                            // 画面へ返信するのでフラグをtrueにする
                            bFlag = true;
                            // 監視装置情報を取得する
                            sotiListBO = (ManyAlarmMaskListBO) sotiGetList.get(0);
                        } else {
                            // 該当データ無し時のメッセージ
                            String [] strErrMessageValues = new String[2];
                            strErrMessageValues[0] = E_SOTI;
                            strErrMessageValues[1] = maMaskIFBO.getSotiId();
                            writeWarningNoDataLog(userId, strErrMessageValues);
                        }
                    } else if (getMaMaskListBO.getMbFlg() == MbFlgConstants.BKUPRE) {
                        // 簡易ＲＥなので簡易ＲＥ取得処理実行
                        KanniReGetDAO kanniReGet = new KanniReGetDAO(userId);
                        List kanniReGetList = (List) kanniReGet.select(conn, maMaskIFBO);
                        if (kanniReGetList.size() > 0) {
                            // 画面へ返信するのでフラグをtrueにする
                            bFlag = true;
                            // 簡易ＲＥ情報を取得する
                            sotiListBO = (ManyAlarmMaskListBO) kanniReGetList.get(0);
                        } else {
                            // 該当データ無し時のメッセージ
                            String [] strErrMessageValues = new String[2];
                            strErrMessageValues[0] = E_KANNIRE;
                            strErrMessageValues[1] = maMaskIFBO.getSotiId();
                            writeWarningNoDataLog(userId, strErrMessageValues);
                        }
                    } else {
                        // Ｍ系でも簡易ＲＥでもない状態
                        String [] strErrMessageValues = new String[2];
                        strErrMessageValues[0] = A_MB_FLG;
                        strErrMessageValues[1] = String.valueOf(getMaMaskListBO.getMbFlg());
                        // Ｍ系でも簡易ＲＥでもない状態の警告ログ出力
                        writeWarningParamLog(userId, strErrMessageValues);
                    }
                    // 画面へ返信するかどうかの判定
                    if (bFlag) {
                        // 装置の情報を設定する
                        setBodyKeihorBO(
                            getMaMaskListBO,
                            sotiListBO);
                        // 警報履歴データの編集を行なう
                        createBodyKeihorBO(
                                maMaskListBO,
                                getMaMaskListBO,
                                conn,
                                mapBlrank,
                                mapHeHuFlg);
                        // 編集結果を返信データとしてに格納する
                        list.add(maMaskListBO);
                    }
                }
            }
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return list;
    }

    /**
     * <p>[概 要] 装置情報作成処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param getMaMaskListBO 処理結果取得対象格納オブジェクト
     * @param sotiListBO 装置情報格納オブジェクト
     */
    private void setBodyKeihorBO(
            ManyAlarmMaskListBO getMaMaskListBO,
            ManyAlarmMaskListBO sotiListBO)
    {
        getMaMaskListBO.setSotNm1(sotiListBO.getSotNm1());
        getMaMaskListBO.setSotNm2(sotiListBO.getSotNm2());
        getMaMaskListBO.setGoki(sotiListBO.getGoki());
        getMaMaskListBO.setKikiCd(sotiListBO.getKikiCd());
        getMaMaskListBO.setSotiSisnkaiCd(sotiListBO.getSotiSisnkaiCd());
    }

    /**
     * <p>[概 要] 警報履歴データ編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setMaMaskListBO 処理結果設定対象格納オブジェクト
     * @param getMaMaskListBO 処理結果取得対象格納オブジェクト
     * @param conn ＤＢコネクション
     * @param mapBlrank 結果電文補助Hapオブジェクト格納オブジェクト ビルランク
     * @param mapHeHuFlg 結果電文補助Hapオブジェクト格納オブジェクト 発生復旧
     * @throws SQLException 業務ロジック実行に失敗した場合
     */
    private void createBodyKeihorBO(
            ManyAlarmMaskListBO setMaMaskListBO,
            ManyAlarmMaskListBO getMaMaskListBO,
            DBConnection conn,
            HashMap mapBlrank,
            HashMap mapHeHuFlg)
    throws SQLException {

        // ビルランクの設定
        String blrankNm =
            (String) mapBlrank.get(String.valueOf(getMaMaskListBO.getBlrankCd()));
        if (blrankNm == null) {
            // 全角の"？"一文字代入
            blrankNm = PaddingCharConstants.DOUBLE_QUEST;
        }
        // ビルランクの設定
        setMaMaskListBO.setBlrank(blrankNm);

        // 発生復旧の設定
        String heHuFlgNm =
            (String) mapHeHuFlg.get(String.valueOf(getMaMaskListBO.getHeHuFlg()));
        if (heHuFlgNm == null) {
            // 全角の"？"二文字代入
            heHuFlgNm = StringUtil.rightPadding(
                    "", PaddingCharConstants.DOUBLE_QUEST, 4);
        }
        // 発生復旧の設定
        setMaMaskListBO.setHeHuFlgNm(heHuFlgNm);

        // 資産管理会社名称（ビル）取得のためにビル資産管理会社ＣＤを取得
        String sisnkaiNmBil = eSisnKaiGet(
                getMaMaskListBO.getBillSisnkaiCd(),
                conn);

        StringBuffer billSisnkai = new StringBuffer(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        billSisnkai.append(sisnkaiNmBil);
        setMaMaskListBO.setBillSisnkai(billSisnkai.toString());

        // 資産管理会社名称（監視装置）取得のためにビル資産管理会社ＣＤを取得
        String sisnkaiNmSot = eSisnKaiGet(
                getMaMaskListBO.getSotiSisnkaiCd(),
                conn);

        setMaMaskListBO.setSotiSisnkai(sisnkaiNmSot);

        // 発生復旧フラグ
        setMaMaskListBO.setHeHuFlg(getMaMaskListBO.getHeHuFlg());
        // フロア名称
        StringBuffer sbFloorNm = new StringBuffer(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        sbFloorNm.append(getMaMaskListBO.getFloorNm());
        setMaMaskListBO.setFloorNm(sbFloorNm.toString());
        // 警報発生・復旧日時
        setMaMaskListBO.setKhafuDt(getMaMaskListBO.getKhafuDt());
        // 警報内容名称
        setMaMaskListBO.setKeihouNm(getMaMaskListBO.getKeihouNm());
        // 警報種別名称
        setMaMaskListBO.setKeihousbtNm(getMaMaskListBO.getKeihousbtNm());
        // 警報日時識別
        setMaMaskListBO.setKeihodtSbt(getMaMaskListBO.getKeihodtSbt());
        // 対応分類名称
        setMaMaskListBO.setTaioubunruiNm(getMaMaskListBO.getTaioubunruiNm());
        // ブロック支店名称
        setMaMaskListBO.setSitenNm(getMaMaskListBO.getSitenNm());
        // 県域支店名称
        setMaMaskListBO.setEigyoNm(getMaMaskListBO.getEigyoNm());
        // サービスセンタ名称
        setMaMaskListBO.setScNm(getMaMaskListBO.getScNm());
        // ビル名称
        setMaMaskListBO.setBillNm(getMaMaskListBO.getBillNm());
        // 監視装置名称（共有）
        setMaMaskListBO.setSotNm1(getMaMaskListBO.getSotNm1());
        // 監視装置名称（個別）
        setMaMaskListBO.setSotNm2(getMaMaskListBO.getSotNm2());
        // 号器
        setMaMaskListBO.setGoki(getMaMaskListBO.getGoki());
        // 機器品名ＣＤ
        setMaMaskListBO.setKikiCd(getMaMaskListBO.getKikiCd());
        // ビルＩＤ
        setMaMaskListBO.setBilId(getMaMaskListBO.getBilId());
    }

    /**
     * <p>[概 要] 発生／復旧区分取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param map 発生／復旧区分Hapオブジェクト格納オブジェクト
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void selectHeFu(
            DBConnection conn,
            HashMap map)
    throws SQLException {

        Iterator it = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.GEN_REST_KBN);
        HashMap data = null;

        if (it != null) {
            while (it.hasNext()) {
                data = (HashMap) it.next();
                map.put(data.get(MultipurpCodeManager.CODE_PROP),
                        data.get(MultipurpCodeManager.CODE_PROP1));
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("mapHeHuFlg = " + map.toString());
        }
    }

    /**
     * <p>[概 要] ビルランク取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param map ビルランクHapオブジェクト格納オブジェクト
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void selectBillRank(
            DBConnection conn,
            HashMap map)
    throws SQLException {

        Iterator it = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.BILL_RANK);
        HashMap data = null;

        if (it != null) {
            while (it.hasNext()) {
                data = (HashMap) it.next();
                map.put(data.get(MultipurpCodeManager.CODE_PROP),
                        data.get(MultipurpCodeManager.CODE_PROP_NM));
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("mapBlrank = " + map.toString());
        }
    }

    /**
     * <p>[概 要] 資産管理会社取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnkaiCd 資産管理会社CD
     * @param conn ＤＢコネクション
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @return 資産管理会社
     */
    private String eSisnKaiGet(
            int sisnkaiCd,
            DBConnection conn)
    throws SQLException {

        String sisnkaiNm = "";

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        select.column("A_SISNKAI_NM");

        where.intColumn("A_SISNKAI_CD").equal(sisnkaiCd);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        Iterator it = SimpleSQLExecuter.select(conn, "E_SISNKAI", select, where, hint).iterator();

        if (it.hasNext()) {
            HashMap map = (HashMap) it.next();
            sisnkaiNm = (String) map.get("A_SISNKAI_NM");
        } else {
            sisnkaiNm = StringUtil.rightPadding(sisnkaiNm, PaddingCharConstants.DOUBLE_QUEST, 40);
        }
        return sisnkaiNm;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 情報が取得できない場合に警告ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param userId ユーザーＩＤ
     * @param maMaskIFBO 多発警報設定情報
     */
    private void writeWarningKeihorNoDataLog(
            String messageId,
            String userId,
            ManyAlarmMaskIFBO maMaskIFBO)
    {
        String [] strErrMessageValues = new String[6];
        // 警報履歴取得パラメータ格納
        // 警報内容ＣＤ
        strErrMessageValues[0] = String.valueOf(maMaskIFBO.getKeihouCd());
        // 警報種別ＣＤ
        strErrMessageValues[1] = String.valueOf(maMaskIFBO.getKeihousbtCd());
        // 警報識別ＣＤ
        strErrMessageValues[2] = String.valueOf(maMaskIFBO.getKeihoSibtCd());
        // 警報識別詳細ＣＤ
        strErrMessageValues[3] = String.valueOf(maMaskIFBO.getKeihoSistCd());
        // 監視装置ＩＤ
        strErrMessageValues[4] = maMaskIFBO.getSotiId();
        // 警告ログ出力
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageValues(strErrMessageValues);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 該当データ無し時の警告ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param strErrMessageValues エラーメッセージのプレースホルダに埋め込む値
     */
    private void writeWarningNoDataLog(String userId,
            String [] strErrMessageValues)
    {
        // ログ出力
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NODATA_ERROR_LOG);
        logHelper.setMessageValues(strErrMessageValues);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] パラメータ設定誤り警告ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param strErrMessageValues エラーメッセージのプレースホルダに埋め込む値
     */
    private void writeWarningParamLog(String userId,
            String [] strErrMessageValues)
    {
        // 警告ログ出力
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageValues(strErrMessageValues);
        logHelper.setMessageId(PARAM_ERROR_LOG);
        logHelper.writeLog();
    }
}

/*
 * $Log: ManyAlarmSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
