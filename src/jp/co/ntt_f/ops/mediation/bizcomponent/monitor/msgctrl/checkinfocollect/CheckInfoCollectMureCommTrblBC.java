package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KekkaConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0306SI4 追加開始
import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
// CWK2-0306SI4 追加終了
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.CheckInfoExtrEndBO;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
//CWK2-0018PT3 削除開始
//import jp.co.ntt_f.ops.message.eis.node.TestCheckInfoGetCompBO;
//import jp.co.ntt_f.ops.message.eis.node.items.EnsknId;
//CWK2-0018PT3 削除終了
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.ShindanG;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 診断情報収集ＭＵＲＥ通信異常処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 診断情報収集ＭＵＲＥ通信異常処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/05 CWK2-0128 SI4 対応。
 *            2006/05/29 CWK2-0306 SI4 対応。
 *            2006/07/26 CWK2-0018 PT3 対応。
 *            2006/08/29 CWK2-0013 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/04/05 藤本 薫 CWK2-0128 SI4 バグ修正
 * @author 2006/05/29 野崎 啓史 CWK2-0306 SI4 バグ修正
 * @author 2006/07/26 伊藤 正顕 CWK2-0018 PT3 バグ修正
 * @author 2006/08/29 野崎 啓史 CWK2-0013 MA 故障対応
 */
public final class CheckInfoCollectMureCommTrblBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectMureCommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1856";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "診断情報収集ＭＵＲＥ通信異常処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CheckInfoCollectMureCommTrblBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CheckInfoCollectMureCommTrblBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoCollectMureCommTrblBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public CheckInfoCollectMureCommTrblBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        CheckInfoCollectLogUtil.writeStartLog(FUNCTION_NAME, req.getUserId());

    }

    /**
     * <p>[概 要] 診断情報収集ＭＵＲＥ通信異常処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 診断情報収集ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 診断情報収集ＭＵＲＥ通信異常処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        try {

            AbstractNodeMessage req = (AbstractNodeMessage) context
                            .get(IEisMessage.RECEIVED_MESSAGE_KEY);

            if (!req.getMessageId().equals(MureCommTrblNoticeBO.MESSAGE_ID.getValue())) {
                // SNMP通信異常通知の場合
                // 処理終了
                return;
            }

            // MURE通信異常通知電文取得
            MureCommTrblNoticeBO recvMureBO = (MureCommTrblNoticeBO) context
                            .get(IEisMessage.RECEIVED_MESSAGE_KEY);

            HeHuFlg heHuFlg = recvMureBO.getHeHuFlg();
            if (heHuFlg.isGen()) {
                // 発生・復旧フラグが"発生"の場合

                // DBコネクションの取得
                DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

                // 最新の診断情報を取得
                CheckInfoGetBO condBO = new CheckInfoGetBO();
                condBO.setCenterDivId(recvMureBO.getCenterDivId().getValue());
                condBO.setXferId(recvMureBO.getXferId().getValue());
                condBO.setXferunitId(recvMureBO.getXferunitId().getValue());
                condBO.setSotiId(recvMureBO.getSotiId().getValue());
                Iterator it = new CheckInfoGet2DAO(recvMureBO.getUserId()).select(conn, condBO).iterator();

                CheckInfoCollectMonitorEquipInfoGetDAO getDAO
                        = new CheckInfoCollectMonitorEquipInfoGetDAO(recvMureBO.getUserId());
                List sendList = new ArrayList();
                //CWK2-0018PT3 削除開始
                //List sendList2 = new ArrayList();
                //CWK2-0018PT3 削除終了

                // 監視装置IDごとに処理
                while (it.hasNext()) {

                    // CWK2-0306SI4 修正開始
                    // // 診断情報取得
                    // CheckInfoGetBO checkBO = (CheckInfoGetBO)it.next();
                    // 装置情報
                    CheckInfoGetBO sotiBO = (CheckInfoGetBO)it.next();
                    CheckInfoGetBO checkBO = null;
                    Iterator sindanIt = new CheckInfoGetDAO(recvMureBO.getUserId()).select(conn, sotiBO).iterator();
                    if (sindanIt.hasNext()) {
                        // 最新の診断情報が取得できた場合
                        // 診断情報取得
                        checkBO = (CheckInfoGetBO)sindanIt.next();
                    }
                    // CWK2-0306SI4 修正終了

                    if (MHH.isDebug()) {
                        MHH.debug("診断情報：" + checkBO);
                    }

                    // 監視装置情報取得
                    CheckInfoCollectMonitorEquipInfoGetBO condEquipBO = new CheckInfoCollectMonitorEquipInfoGetBO();
                    condEquipBO.setShoriKbn(CheckInfoCollectMonitorEquipInfoGetBO.SQL_MURENGUPD);
                    // CWK2-0306SI4 修正開始
                    // condEquipBO.setSotiId(checkBO.getSotiId());
                    condEquipBO.setSotiId(sotiBO.getSotiId());
                    // CWK2-0306SI4 修正終了
                    Iterator it2 = getDAO.select(conn, condEquipBO).iterator();

                    if (!it2.hasNext()) {
                        // 監視装置情報が取得できなかった場合
                        // CWK2-0128 SI4 修正開始
                        // if (MHH.isDebug()) {
                        //     MHH.debug("監視装置情報なし");
                        // }
                        // エラーログ出力
                        CheckInfoCollectLogUtil.writeDBErrorLog(recvMureBO.getUserId(),
                                        "E_SOTI, E_XFER, E_KIKIBILL, E_SITEN, E_EIGYO, E_SC"
                                        + ", E_STFOOR, E_SISNKAI, E_SISNJGSH",
                                        "A_SOTI_ID = " + condEquipBO.getSotiId());
                        // CWK2-0128 SI4 修正終了
                        continue;
                    }

                    CheckInfoCollectMonitorEquipInfoGetBO equipBO
                                    = (CheckInfoCollectMonitorEquipInfoGetBO)it2.next();

                    if (MHH.isDebug()) {
                        MHH.debug("監視装置情報：" + equipBO);
                    }

                    // CWK2-0306SI4 追加開始
                    if (checkBO == null) {
                        checkBO = new CheckInfoGetBO();
                        checkBO.setDtDiFlg(sotiBO.getDtDiFlg());
                        String shindanG = OracleSequenceGenerator.nextStringValue(conn, "A_SHINDAN_G_SEQ", 12);
                        checkBO.setShindanG(shindanG);
                        checkBO.setSouchiNo("00");
                    }
                    // CWK2-0306SI4 追加終了

                    // 診断情報収集MURE通信異常登録
                    insertCheckCommTrbl(conn, recvMureBO, checkBO, equipBO);

                    //診断情報採取終了情報の作成
                    CheckInfoExtrEndBO endinfoBO = new CheckInfoExtrEndBO();
                    //監視装置ID
                    endinfoBO.setSotiId(new SotiId(equipBO.getSotiId()));
                    //診断グループ識別
                    endinfoBO.setShindanG(new ShindanG(checkBO.getShindanG()));
                    //東西OPC識別コード
                    endinfoBO.setOpcSbtCd(req.getOpcSbtCd());
                    //送信元機能ID
                    endinfoBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                    //送信元機能名
                    endinfoBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                    if (MHH.isDebug()) {
                        MHH.debug("診断情報採取終了情報電文：" + endinfoBO.toString());
                    }
                    sendList.add(endinfoBO);

                    //CWK2-0018PT3 削除開始
//                    if (checkBO.getEnsknId() != NullValueConstants.LONG_NULL) {
//                        // 遠隔試験管理IDに設定がある場合
//                        // 試験診断情報取得完了電文作成
//                        TestCheckInfoGetCompBO testCheckBO = new TestCheckInfoGetCompBO();
//                        testCheckBO.setEnsknId(new EnsknId(checkBO.getEnsknId()));
//                        // ※診断グループ識別は設定なし
//                        testCheckBO.setOpcSbtCd(recvMureBO.getOpcSbtCd());
//                        testCheckBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
//                        testCheckBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
//                        if (MHH.isDebug()) {
//                            MHH.debug("試験診断情報取得完了電文：" + testCheckBO);
//                        }
//                        sendList2.add(testCheckBO);
//
//                    }
                    //CWK2-0018PT3 削除終了
                }

                if (!sendList.isEmpty()) {
                    // 診断情報送信処理に電文を送信
                    context.put(CheckInfoExtrEndBO.MESSAGE_ID.toString(),
                                sendList.toArray(new CheckInfoExtrEndBO[sendList.size()]));
                }
                //CWK2-0018PT3 削除開始
//                if (!sendList2.isEmpty()) {
//                    // 診断情報送信処理に電文を送信
//                    context.put(TestCheckInfoGetCompBO.MESSAGE_ID.toString(),
//                                sendList2.toArray(new TestCheckInfoGetCompBO[sendList2.size()]));
//                }
                //CWK2-0018PT3 削除終了

                // 診断情報取得依頼削除
                CheckInfoGetReqDeleteBO condDelBO = new CheckInfoGetReqDeleteBO();
                condDelBO.setCenterDivId(recvMureBO.getCenterDivId().getValue());
                condDelBO.setXferId(recvMureBO.getXferId().getValue());
                condDelBO.setXferunitId(recvMureBO.getXferunitId().getValue());
                condDelBO.setSotiId(recvMureBO.getSotiId().getValue());
                condDelBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                new CheckInfoGetReqDeleteMureCommTrblDAO(recvMureBO.getUserId()).delete(conn, condDelBO);

            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 診断情報収集MURE通信異常登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvMureBO MURE通信異常通知電文
     * @param checkBO 診断情報
     * @param equipBO 監視装置情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertCheckCommTrbl(DBConnection conn, MureCommTrblNoticeBO recvMureBO, CheckInfoGetBO checkBO,
                                       CheckInfoCollectMonitorEquipInfoGetBO equipBO) throws SQLException {

        CheckEntryBO entryBO = new CheckEntryBO();

        // CWK2-0306SI4 追加開始
        String shindanG = checkBO.getShindanG();
        String souchiNo = checkBO.getSouchiNo();
        int sikibetuFlg = checkBO.getSikibetuFlg();
        if (checkBO.getSotiId() == null) {
            sikibetuFlg = checkBO.getDtDiFlg() == CheckGetReqGroup.DTDI_FLG_ON
                    ? SikibetuFlgConstants.REMOTE_TEST_CHECK : SikibetuFlgConstants.TROUBLE_CHECK;
            checkBO = null;
        }
        // CWK2-0306SI4 追加終了

        // 処理区分
        entryBO.setShoriKbn(CheckEntryBO.SQL_MURENGUPD);
        // 診断ＩＤ
        entryBO.setSindanId(OracleSequenceGenerator.nextLongValue(conn, "A_SINDAN_ID_SEQ"));
        // ブロック支店ＣＤ
        entryBO.setSitenCd(equipBO.getSitenCd());
        // ブロック支店履歴ＩＤ
        entryBO.setSitenRid(equipBO.getSitenRid());
        // 県域支店ＣＤ
        entryBO.setEigyoCd(equipBO.getEigyoCd());
        // 県域支店履歴ＩＤ
        entryBO.setEigyoRid(equipBO.getEigyoRid());
        // サービスセンタＣＤ
        entryBO.setScCd(equipBO.getScCd());
        // サービスセンタ履歴ＩＤ
        entryBO.setScRid(equipBO.getScRid());
        // ビルＩＤ
        entryBO.setBillId(equipBO.getBillId());
        // ビル履歴ＩＤ
        entryBO.setBillRid(equipBO.getBillRid());
        // 設置フロアＣＤ
        entryBO.setFloorCd(equipBO.getFloorCd());
        // 設置フロア名称
        entryBO.setFloorNm(equipBO.getFloorNm());
        // 監視装置ＩＤ
        entryBO.setSotiId(equipBO.getSotiId());
        // 監視装置履歴ＩＤ
        entryBO.setKsouchiRid(equipBO.getKsouchiRid());
        // 資産管理会社履歴ＩＤ（ビル）
        entryBO.setSisnkaiBkRid(equipBO.getSisnkaiBkRid());
        // 資産管理会社履歴ＩＤ（装置）
        entryBO.setSisnkaiSoRid(equipBO.getSisnkaiSoRid());
        // 資産管理事業所履歴ＩＤ
        entryBO.setSisnjgshRid(equipBO.getSisnjgshRid());
        // 診断情報取得日時
        //（SYSDATE）
        // 遠隔試験管理ＩＤ
        // CWK2-0306SI4 修正行
        //entryBO.setEnsknId(checkBO.getEnsknId());
        entryBO.setEnsknId(checkBO != null ? checkBO.getEnsknId() : NullValueConstants.LONG_NULL);
        // ＲＥ・ＵＡ番号
        entryBO.setReUaNo(equipBO.getXferuaNo());
        // シリアルチャネル番号
        entryBO.setSerialChNo(equipBO.getSerialChNo());
        // 予備
        //(未設定)
        // 時計情報
        // CWK2-0306SI4 修正行
        //entryBO.setTime(checkBO.getTime());
        entryBO.setTime(checkBO != null ? checkBO.getTime() : null);
        // 処理番号
        //（スペース）
        // テキスト管理番号
        entryBO.setTextNo(0);
        // 継続フラグ
        // CWK2-0013MA 修正行
        //entryBO.setKizokuFlg(KizokuFlgConstants.FLAG_ON);
        entryBO.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
        // 識別フラグ
        // CWK2-0306SI4 修正行
        //entryBO.setSikibetuFlg(checkBO.getSikibetuFlg());
        entryBO.setSikibetuFlg(sikibetuFlg);
        // 診断情報１
        //（未設定）
        // 診断情報２
        //（未設定）
        // CWK2-0306SI4 修正開始
        // // 診断グループ識別
        // entryBO.setShindanG(checkBO.getShindanG());
        // // 装置番号
        // entryBO.setSouchiNo("00");
        // 診断グループ識別
        entryBO.setShindanG(shindanG);
        // 装置番号
        entryBO.setSouchiNo(souchiNo);
        // CWK2-0306SI4 修正終了
        // 結果
        entryBO.setKekka(KekkaConstants.ERROR);
        // エラーＣＤ
        String errorCd = null;
        if (recvMureBO.getCenterDivId().getValue() != null) {
            errorCd = ErrorCdConstants.MURE_COMM_ERROR;
        } else if (recvMureBO.getXferId().getValue() != null) {
            errorCd = ErrorCdConstants.RE_COMM_ERROR;
        } else if (recvMureBO.getXferunitId().getValue() != null) {
            errorCd = ErrorCdConstants.SOTI_COMM_ERROR;
        } else if (recvMureBO.getSotiId().getValue() != null) {
            errorCd = ErrorCdConstants.SOTI_COMM_ERROR;
        }
        entryBO.setErrorCd(errorCd);
        // CWK2-0306SI4 修正開始
        // // 子監視装置ＩＤ
        // //（未設定）
        // // 子監視装置履歴ＩＤ
        // //（未設定）
        if (checkBO != null) {
            // 子監視装置ＩＤ（診断情報有り）
            entryBO.setKoSotiId(checkBO.getKoSotiId());
            // 子監視装置履歴ＩＤ（診断情報有り）
            entryBO.setKoSotiRid(checkBO.getKoSotiRid());
        } else {
            // 子監視装置ＩＤ（診断情報無し）
            entryBO.setKoSotiId(equipBO.getSotiId());
            // 子監視装置履歴ＩＤ（診断情報無し）
            entryBO.setKoSotiRid(equipBO.getKsouchiRid());
        }
        // CWK2-0306SI4 修正終了
        // レコード更新日時
        //（SYSDATE）
        // レコード更新者
        entryBO.setRecUpdateId(FUNCTION_ID);

        //診断テーブル登録
        new CheckEntryDAO(recvMureBO.getUserId()).insert(conn, entryBO);

    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        CheckInfoCollectLogUtil.writeEndLog(FUNCTION_NAME, req.getUserId());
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
 * $Log: CheckInfoCollectMureCommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
