package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import java.sql.SQLException;
// CWK2-0083SP 追加開始
import java.util.ArrayList;
import java.util.HashMap;
// CWK2-0083SP 追加終了
import java.util.Collection;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0083SP 追加開始
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
//CWK2-0083SP 追加終了
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.constants.ZoneNoConstants;
import jp.co.ntt_f.ops.message.eis.common.items.SeigyoRelayNo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl.GeneralEquipRemoteCtrlReqBO;
import jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl.MacsAirconOpeStatChgReqBO;
import jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl.MacsAirconOpeStatChgReqGroup;
import jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl.MacsAirconOpeStatChgReqGroupGroup;
import jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl.MacsAirconTemptSetupValChgReqBO;
import jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl.MacsAirconTemptSetupValChgReqGroup;
import jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl.MacsAirconTemptSetupValChgReqGroupGroup;
import jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl.MacsAirconTemptSetupValGetReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通信サーバ特定処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 通信サーバ特定処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/18 CWK2-0083 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/5/18 野崎 啓史 CWK2-0083 SP 機能改善
 */
final class CommServerSpecifyBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommServerSpecifyBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "通信サーバ特定処理";

    /**
     * 温度設定値のスペースです。
     */
    private static final String ONDOSET_SPACE = "   "; // 半角スペース3

    /**
     * 空調温度設定値情報要求
     */
    private static final String AIRCONTEMPTSETUPVALINFO = "30";

    /**
     * 空調温度設定値変更要求
     */
    private static final String AIRCONTEMPTSETUPVALCHG = "31";

    // CWK2-0083SP 追加開始
    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CommServerSpecifyBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);
    // CWK2-0083SP 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CommServerSpecifyBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CommServerSpecifyBC(BusinessComponentContext context) {
        super(context);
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
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        RemoteCtrlLogUtil.writeStartLog(FUNCTION_NAME, req.getUserId());
    }

    /**
     * <p>[概 要] 通信サーバ特定処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 通信サーバ特定処理に失敗した場合
     * @throws EscapeBusinessComponentException 通信サーバ特定処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (req.getMessageId().equals(GeneralEquipRemoteCtrlReqBO.MESSAGE_ID)) {
                generalEquipRemoteCtrlMain(conn, (GeneralEquipRemoteCtrlReqBO) req, context);

            } else if (req.getMessageId().equals(MacsAirconOpeStatChgReqBO.MESSAGE_ID)) {
                macsAirconSerialCtrlMain(conn, (MacsAirconOpeStatChgReqBO) req, context);

            } else if (req.getMessageId().equals(MacsAirconTemptSetupValGetReqBO.MESSAGE_ID)) {
                macsAirconTemptSetupValGetMain(conn, (MacsAirconTemptSetupValGetReqBO) req, context);

            } else if (req.getMessageId().equals(MacsAirconTemptSetupValChgReqBO.MESSAGE_ID)) {
                macsAirconTemptSetupValChgMain(conn, (MacsAirconTemptSetupValChgReqBO) req, context);

            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要]  一般設備遠隔制御要求電文用です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param reqBo 一般設備遠隔制御要求電文オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 通信サーバ特定処理に失敗した場合
     * @throws BusinessComponentException 通信サーバ特定処理に失敗した場合
     */
    private void generalEquipRemoteCtrlMain(DBConnection conn, GeneralEquipRemoteCtrlReqBO reqBo,
                    BusinessComponentContext context) throws SQLException, BusinessComponentException,
                    EscapeBusinessComponentException {

        // 遠隔制御対象装置の取得
        Collection ret = remoteCtrlTargetEquipGet(conn, reqBo.getYoukyukId(), reqBo.getUserId());
        Iterator it = ret.iterator();
        RemoteCtrlTargetEquipGetBO rcBo = (RemoteCtrlTargetEquipGetBO) it.next();

        // CWK2-0083SP 修正開始
        // // 制御依頼情報存在チェック
        // CtrlReqInfoGetBO infoBo = ctrlReqInfoGet(conn, reqBo.getYoukyukId(), reqBo.getSotiId(), reqBo.getUserId());

        // //制御依頼グループIDの取得
        // long seigyoGid = getSeigyoGid(conn, infoBo);
        // 制御依頼情報存在チェック及び制御依頼グループID取得
        long[] seigyoGidCheck = getSeigyoGidCheck(conn, reqBo.getYoukyukId(), reqBo.getSotiId(), reqBo.getUserId());
        long seigyoGid = seigyoGidCheck[0];
        // CWK2-0083SP 修正終了

        // CWK2-0083SP 修正開始
        // 制御依頼日時
        // String seigyoMdt = SequenceSeigyoMdt.getSeigyoMdt(conn, seigyoGid, reqBo.getContlKbn());
        String seigyoMdt = SequenceSeigyoMdt.getSeigyoMdt(conn, seigyoGid, reqBo.getContlKbn(), null);
        // CWK2-0083SP 修正終了

        // 制御・リレー番号(DEC)⇒処理番号(HEX)の変換
        SeigyoRelayNo seigyoRelayNo = new SeigyoRelayNo(reqBo.getSeigyoRelayNo());
        String shoriNo = seigyoRelayNo.toDBValue();

        // レコード更新者
        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = RemoteCtrlConstants.FUNCTION_ID;
        }

        // 制御依頼情報登録
        CtrlReqInfoEntryBO insBo = new CtrlReqInfoEntryBO();
        CtrlReqInfoEntryDAO insDao = new CtrlReqInfoEntryDAO(reqBo.getUserId());
        insBo.setSeigyoGid(seigyoGid);
        insBo.setSeigyoMdt(seigyoMdt);
        insBo.setContlKbn(reqBo.getContlKbn());
        insBo.setEnkseId(reqBo.getEnkseId());
        insBo.setMacsSeigyosId(RemoteCtrlConstants.DEFAULT_MACS_SEIGYOS_ID);
        insBo.setYoukyukId(reqBo.getYoukyukId());
        insBo.setWebSikibetu(String.valueOf(reqBo.getHwebFlg()));
        insBo.setSotiId(reqBo.getSotiId());
        insBo.setReUaNo(rcBo.getXferuaNo());
        insBo.setSerialChNo(rcBo.getSerialChNo());
        insBo.setZoneNo(RemoteCtrlConstants.DEFAULT_ZONE_NO);
        insBo.setUnitNo(RemoteCtrlConstants.DEFAULT_UNIT_NO);
        insBo.setOndoSet(RemoteCtrlConstants.DEFAULT_ONDO_SET);
        insBo.setShoriNo(shoriNo);
        insBo.setTextNo(reqBo.getTextNo());
        insBo.setUketuke(RemoteCtrlConstants.UKETUKE);
        insBo.setIraiStsCd(IraiStsCdConstants.CONNECTION);
        insBo.setRecUpdateId(recUpdateId);
        insDao.insert(conn, insBo);

        // 処理継続判定
        // CWK2-0083SP 修正開始
        // if ((infoBo.getRequestCount() > 0) || (infoBo.getFinCount() > 0)) {
        if (seigyoGidCheck[1] == 1) {
        // CWK2-0083SP 修正終了
            return;
        }

        // 制御依頼実行処理呼出
        actionCtrlReqActBC(conn, seigyoGid, reqBo.getSotiId(), context);
    }

    /**
     * <p>[概 要] MACS空調運転状態変更要求電文用です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param reqBo MACS空調運転状態変更要求電文オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 通信サーバ特定処理に失敗した場合
     * @throws BusinessComponentException 通信サーバ特定処理に失敗した場合
     */
    private void macsAirconSerialCtrlMain(DBConnection conn, MacsAirconOpeStatChgReqBO reqBo,
                    BusinessComponentContext context) throws SQLException, BusinessComponentException,
                    EscapeBusinessComponentException {

        // 遠隔制御対象装置の取得
        Collection ret = remoteCtrlTargetEquipGet(conn, reqBo.getYoukyukId(), reqBo.getUserId());
        Iterator it = ret.iterator();
        RemoteCtrlTargetEquipGetBO rcBo = (RemoteCtrlTargetEquipGetBO) it.next();

        // CWK2-00083SP 修正開始
        // // 制御依頼情報存在チェック
        // CtrlReqInfoGetBO infoBo = ctrlReqInfoGet(conn, reqBo.getYoukyukId(), reqBo.getSotiId(), reqBo.getUserId());

        // //制御依頼グループIDの取得
        // long seigyoGid = getSeigyoGid(conn, infoBo);
        // 制御依頼情報存在チェック及び制御依頼グループID取得
        long[] seigyoGidCheck = getSeigyoGidCheck(conn, reqBo.getYoukyukId(), reqBo.getSotiId(), reqBo.getUserId());
        long seigyoGid = seigyoGidCheck[0];
        // CWK2-0083SP 修正終了

        // レコード更新者
        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = RemoteCtrlConstants.FUNCTION_ID;
        }

        // CWK2-0083SP 追加開始
        // 制御依頼より温度取得の次の要求を取得
        String nextMdt = getNextRequest(conn, seigyoGid);
        // CWK2-0083SP 追加終了

        // 繰り返し処理
        for (int i = 0; i < reqBo.getZoneInfoNum() && i < reqBo.getGroup().length; i++) {

            MacsAirconOpeStatChgReqGroup grp = reqBo.getGroup()[i];

            // 繰り返し処理
            for (int j = 0; j < grp.getUnitInfoNum() && j < grp.getGroup().length; j++) {

                MacsAirconOpeStatChgReqGroupGroup gGrp = grp.getGroup()[j];

                // MACS空調遠隔制御設定の取得
                long macsSeigyosId = macsAirconRemoteCtrlSetupGet(conn, grp.getZoneNo(), gGrp.getUnitNo(), reqBo
                                .getEnkseId(), reqBo.getUserId());

                // CWK2-0083SP 修正開始
                // 制御依頼日時
                // String seigyoMdt = SequenceSeigyoMdt.getSeigyoMdt(conn, seigyoGid, reqBo.getContlKbn());
                String seigyoMdt = SequenceSeigyoMdt.getSeigyoMdt(conn, seigyoGid, reqBo.getContlKbn(), nextMdt);
                // CWK2-0083SP 修正終了

                // 制御・リレー番号(DEC)⇒処理番号(HEX)の変換
                SeigyoRelayNo seigyoRelayNo = new SeigyoRelayNo(gGrp.getSeigyoRelayNo());
                String shoriNo = seigyoRelayNo.toDBValue();

                // 制御依頼情報登録
                CtrlReqInfoEntryBO insBo = new CtrlReqInfoEntryBO();
                CtrlReqInfoEntryDAO insDao = new CtrlReqInfoEntryDAO(reqBo.getUserId());
                insBo.setSeigyoGid(seigyoGid);
                insBo.setSeigyoMdt(seigyoMdt);
                insBo.setContlKbn(reqBo.getContlKbn());
                insBo.setEnkseId(reqBo.getEnkseId());
                insBo.setMacsSeigyosId(macsSeigyosId);
                insBo.setYoukyukId(reqBo.getYoukyukId());
                insBo.setWebSikibetu(String.valueOf(reqBo.getHwebFlg()));
                insBo.setSotiId(reqBo.getSotiId());
                insBo.setReUaNo(rcBo.getXferuaNo());
                insBo.setSerialChNo(rcBo.getSerialChNo());
                insBo.setZoneNo(grp.getZoneNo());
                insBo.setUnitNo(gGrp.getUnitNo());
                insBo.setOndoSet(RemoteCtrlConstants.DEFAULT_ONDO_SET);
                insBo.setShoriNo(shoriNo);
                insBo.setTextNo(RemoteCtrlConstants.DEFAULT_TEXT_NO);
                insBo.setUketuke(RemoteCtrlConstants.UKETUKE);
                insBo.setIraiStsCd(IraiStsCdConstants.CONNECTION);
                insBo.setRecUpdateId(recUpdateId);
                insDao.insert(conn, insBo);
            }
        }

        // 処理継続判定
        // CWK2-0083SP 修正開始
        // if ((infoBo.getRequestCount() > 0) || (infoBo.getFinCount() > 0)) {
        if (seigyoGidCheck[1] == 1) {
        // CWK2-0083SP 修正終了
            return;
        }

        // 制御依頼実行処理呼出
        actionCtrlReqActBC(conn, seigyoGid, reqBo.getSotiId(), context);
    }

    /**
     * <p>[概 要] MACS空調温度設定値取得要求電文用です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param reqBo MACS空調温度設定値取得要求電文用
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 通信サーバ特定処理に失敗した場合
     * @throws BusinessComponentException 通信サーバ特定処理に失敗した場合
     */
    private void macsAirconTemptSetupValGetMain(DBConnection conn, MacsAirconTemptSetupValGetReqBO reqBo,
                    BusinessComponentContext context) throws SQLException, BusinessComponentException,
                    EscapeBusinessComponentException {

        // 遠隔制御対象装置の取得
        Collection ret = remoteCtrlTargetEquipGet(conn, reqBo.getYoukyukId(), reqBo.getUserId());
        Iterator it = ret.iterator();
        RemoteCtrlTargetEquipGetBO rcBo = (RemoteCtrlTargetEquipGetBO) it.next();

        // 制御依頼登録件数算出
        int insCnt = 0;
        if (reqBo.getZoneNo().equals(ZoneNoConstants.ALL)) {
            insCnt = 5;
        } else {
            insCnt = 1;
        }

        // CWK2-0083SP 修正開始
        // // 制御依頼情報存在チェック
        // CtrlReqInfoGetBO infoBo = ctrlReqInfoGet(conn, reqBo.getYoukyukId(), reqBo.getSotiId(), reqBo.getUserId());

        // //制御依頼グループIDの取得
        // long seigyoGid = getSeigyoGid(conn, infoBo);
        // 制御依頼情報存在チェック及び制御依頼グループID取得
        long[] seigyoGidCheck = getSeigyoGidCheck(conn, reqBo.getYoukyukId(), reqBo.getSotiId(), reqBo.getUserId());
        long seigyoGid = seigyoGidCheck[0];
        // CWK2-0083SP 修正終了

        // レコード更新者
        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = RemoteCtrlConstants.FUNCTION_ID;
        }

        // 繰り返し処理
        for (int i = 0; i < insCnt; i++) {

            // CWK2-0083SP 修正開始
            // 制御依頼日時
            // String seigyoMdt = SequenceSeigyoMdt.getSeigyoMdt(conn, seigyoGid, reqBo.getContlKbn());
            String seigyoMdt = SequenceSeigyoMdt.getSeigyoMdt(conn, seigyoGid, reqBo.getContlKbn(), null);
            // CWK2-0083SP 修正終了

            // 制御依頼情報登録
            CtrlReqInfoEntryBO insBo = new CtrlReqInfoEntryBO();
            CtrlReqInfoEntryDAO insDao = new CtrlReqInfoEntryDAO(reqBo.getUserId());
            insBo.setSeigyoGid(seigyoGid);
            insBo.setSeigyoMdt(seigyoMdt);
            insBo.setContlKbn(reqBo.getContlKbn());
            insBo.setEnkseId(reqBo.getEnkseId());
            insBo.setMacsSeigyosId(RemoteCtrlConstants.DEFAULT_MACS_SEIGYOS_ID);
            insBo.setYoukyukId(reqBo.getYoukyukId());
            insBo.setWebSikibetu(String.valueOf(reqBo.getHwebFlg()));
            insBo.setSotiId(reqBo.getSotiId());
            insBo.setReUaNo(rcBo.getXferuaNo());
            insBo.setSerialChNo(rcBo.getSerialChNo());
            if (reqBo.getZoneNo().equals(ZoneNoConstants.ALL)) {
                insBo.setZoneNo(getZoneNo(i + 1));
            } else {
                insBo.setZoneNo(reqBo.getZoneNo());
            }
            insBo.setUnitNo(RemoteCtrlConstants.DEFAULT_UNIT_NO);
            insBo.setOndoSet(RemoteCtrlConstants.DEFAULT_ONDO_SET);
            insBo.setShoriNo(AIRCONTEMPTSETUPVALINFO);
            insBo.setTextNo(RemoteCtrlConstants.DEFAULT_TEXT_NO);
            insBo.setUketuke(RemoteCtrlConstants.UKETUKE);
            insBo.setIraiStsCd(IraiStsCdConstants.CONNECTION);
            insBo.setRecUpdateId(recUpdateId);
            insDao.insert(conn, insBo);
        }

        // 処理継続判定
        // CWK2-0083SP 修正開始
        // if ((infoBo.getRequestCount() > 0) || (infoBo.getFinCount() > 0)) {
        if (seigyoGidCheck[1] == 1) {
        // CWK2-0083SP 修正終了
            return;
        }

        // 制御依頼実行処理呼出
        actionCtrlReqActBC(conn, seigyoGid, reqBo.getSotiId(), context);
    }

    /**
     * <p>[概 要] MACS空調温度設定変更要求電文用です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param reqBo MACS空調温度設定変更要求電文オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 通信サーバ特定処理に失敗した場合
     * @throws BusinessComponentException 通信サーバ特定処理に失敗した場合
     */
    private void macsAirconTemptSetupValChgMain(DBConnection conn, MacsAirconTemptSetupValChgReqBO reqBo,
                    BusinessComponentContext context) throws SQLException, BusinessComponentException,
                    EscapeBusinessComponentException {

        // 遠隔制御対象装置の取得
        Collection ret = remoteCtrlTargetEquipGet(conn, reqBo.getYoukyukId(), reqBo.getUserId());
        Iterator it = ret.iterator();
        RemoteCtrlTargetEquipGetBO rcBo = (RemoteCtrlTargetEquipGetBO) it.next();

        // CWK2-0083SP 修正開始
        // // 制御依頼情報存在チェック
        // CtrlReqInfoGetBO infoBo = ctrlReqInfoGet(conn, reqBo.getYoukyukId(), reqBo.getSotiId(), reqBo.getUserId());

        // //制御依頼グループIDの取得
        // long seigyoGid = getSeigyoGid(conn, infoBo);
        // 制御依頼情報存在チェック及び制御依頼グループID取得
        long[] seigyoGidCheck = getSeigyoGidCheck(conn, reqBo.getYoukyukId(), reqBo.getSotiId(), reqBo.getUserId());
        long seigyoGid = seigyoGidCheck[0];
        // CWK2-0083SP 修正終了

        // レコード更新者
        String recUpdateId = reqBo.getPersonalUserId();
        if (recUpdateId == null) {
            recUpdateId = RemoteCtrlConstants.FUNCTION_ID;
        }

        // CWK2-0083SP 追加開始
        // 制御依頼より温度取得の次の要求を取得
        String nextMdt = getNextRequest(conn, seigyoGid);
        // CWK2-0083SP 追加終了

        // 繰り返し処理
        for (int i = 0; i < reqBo.getZoneInfoNum() && i < reqBo.getGroup().length; i++) {

            MacsAirconTemptSetupValChgReqGroup grp = reqBo.getGroup()[i];

            // 繰り返し処理
            for (int j = 0; j < grp.getUnitInfoNum() && j < grp.getGroup().length; j++) {

                MacsAirconTemptSetupValChgReqGroupGroup gGrp = grp.getGroup()[j];

                // MACS空調遠隔制御設定の取得
                long macsSeigyosId = macsAirconRemoteCtrlSetupGet(conn, grp.getZoneNo(), gGrp.getUnitNo(), reqBo
                                .getEnkseId(), reqBo.getUserId());

                // CWK2-0083SP 修正開始
                // 制御依頼日時
                // String seigyoMdt = SequenceSeigyoMdt.getSeigyoMdt(conn, seigyoGid, reqBo.getContlKbn());
                String seigyoMdt = SequenceSeigyoMdt.getSeigyoMdt(conn, seigyoGid, reqBo.getContlKbn(), nextMdt);
                // CWK2-0083SP 修正終了

                // 制御依頼情報登録
                CtrlReqInfoEntryBO insBo = new CtrlReqInfoEntryBO();
                CtrlReqInfoEntryDAO insDao = new CtrlReqInfoEntryDAO(reqBo.getUserId());
                insBo.setSeigyoGid(seigyoGid);
                insBo.setSeigyoMdt(seigyoMdt);
                insBo.setContlKbn(reqBo.getContlKbn());
                insBo.setEnkseId(reqBo.getEnkseId());
                insBo.setMacsSeigyosId(macsSeigyosId);
                insBo.setYoukyukId(reqBo.getYoukyukId());
                insBo.setWebSikibetu(String.valueOf(reqBo.getHwebFlg()));
                insBo.setSotiId(reqBo.getSotiId());
                insBo.setReUaNo(rcBo.getXferuaNo());
                insBo.setSerialChNo(rcBo.getSerialChNo());
                insBo.setZoneNo(grp.getZoneNo());
                insBo.setUnitNo(gGrp.getUnitNo());
                if (gGrp.getOndoSetChgFlg() == 0) {
                    insBo.setOndoSet(ONDOSET_SPACE);
                } else {
                    insBo.setOndoSet(gGrp.getOndoSet());
                }
                insBo.setShoriNo(AIRCONTEMPTSETUPVALCHG);
                insBo.setTextNo(RemoteCtrlConstants.DEFAULT_TEXT_NO);
                insBo.setUketuke(RemoteCtrlConstants.UKETUKE);
                insBo.setIraiStsCd(IraiStsCdConstants.CONNECTION);
                insBo.setRecUpdateId(recUpdateId);
                insDao.insert(conn, insBo);
            }
        }

        // 処理継続判定
        // CWK2-0083SP 修正開始
        // if ((infoBo.getRequestCount() > 0) || (infoBo.getFinCount() > 0)) {
        if (seigyoGidCheck[1] == 1) {
        // CWK2-0083SP 修正終了
            return;
        }

        // 制御依頼実行処理呼出
        actionCtrlReqActBC(conn, seigyoGid, reqBo.getSotiId(), context);
    }

    /**
     * <p>[概 要] 遠隔制御対象装置の取得処理です。</p>
     * <p>[詳 細] 該当データなしの場合ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param youkyukId 要求管理ID
     * @param userId ユーザID
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 通信サーバ特定処理に失敗した場合
     */
    private Collection remoteCtrlTargetEquipGet(DBConnection conn, long youkyukId, String userId) throws SQLException,
                    EscapeBusinessComponentException {
        RemoteCtrlTargetEquipGetBO bo = new RemoteCtrlTargetEquipGetBO();
        RemoteCtrlTargetEquipGetDAO dao = new RemoteCtrlTargetEquipGetDAO(userId);

        bo.setYoukyukId(youkyukId);
        bo.setYoukyuSbt(YoukyuSbtConstants.REMOTE_CONTROL);
        bo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        Collection ret = dao.select(conn, bo);
        if (ret.size() == 0) {
            StringBuffer keys = new StringBuffer();
            keys.append("RQ.A_YOUKYUK_ID = " + youkyukId);
            keys.append(", RQ.A_YOUKYU_SBT = " + YoukyuSbtConstants.REMOTE_CONTROL);
            keys.append(", SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
            RemoteCtrlLogUtil.writeNoDataLog(FUNCTION_NAME, userId, "E_REQUEST RQ, E_SOTI SO", keys.toString());
            throw new EscapeBusinessComponentException();
        }
        return ret;
    }

// CWK2-0083SP 削除開始
//    /**
//     * <p>[概 要] 制御依頼情報の取得処理です。</p>
//     * <p>[詳 細] 該当データなしの場合ログを出力します。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn DBConnection オブジェクト
//     * @param youkyukId 要求管理ID
//     * @param sotiId 監視装置ID
//     * @param userId ユーザID
//     * @return CtrlReqInfoGetBO オブジェクト
//     * @throws SQLException データベースアクセスエラーが発生した場合
//     */
//    private CtrlReqInfoGetBO ctrlReqInfoGet(DBConnection conn, long youkyukId, String sotiId, String userId)
//                    throws SQLException {
//        CtrlReqInfoGetBO bo = new CtrlReqInfoGetBO();
//        CtrlReqInfoGetDAO dao = new CtrlReqInfoGetDAO(userId);
//        CtrlReqInfoGetBO row = null;
//
//        bo.setYoukyukId(youkyukId);
//        bo.setSotiId(sotiId);
//        Iterator it = dao.select(conn, bo).iterator();
//        if (it.hasNext()) {
//            row = (CtrlReqInfoGetBO) it.next();
//        } else {
//            row = new CtrlReqInfoGetBO();
//            row.setConnectionCount(0);
//            row.setFinCount(0);
//            row.setRequestCount(0);
//        }
//        return row;
//    }
// CWK2-0083SP 削除終了

    /**
     * <p>[概 要] 遠隔制御対象装置の取得処理です。</p>
     * <p>[詳 細] 該当データなしの場合ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param zoneNo ゾーン番号
     * @param unitNo MACS空調ユニット番号
     * @param enkseId 遠隔制御設定ID
     * @param userId ユーザID
     * @return MACS空調遠隔制御設定ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 通信サーバ特定処理に失敗した場合
     */
    private long macsAirconRemoteCtrlSetupGet(DBConnection conn, String zoneNo, String unitNo, long enkseId,
                    String userId) throws SQLException, EscapeBusinessComponentException {

        MACSAirconRemoteCtrlSetupGetBO bo = new MACSAirconRemoteCtrlSetupGetBO();
        MACSAirconRemoteCtrlSetupGetDAO dao = new MACSAirconRemoteCtrlSetupGetDAO(userId);

        bo.setZoneNo(zoneNo);
        bo.setUnitNo(unitNo);
        bo.setEnkseId(enkseId);
        Collection ret = dao.select(conn, bo);
        if (ret.size() == 0) {
            StringBuffer keys = new StringBuffer();
            keys.append("A_ZONE_NO = " + zoneNo);
            keys.append(", A_UNIT_NO = " + unitNo);
            keys.append(", A_ENKSE_ID = " + enkseId);
            RemoteCtrlLogUtil.writeNoDataLog(FUNCTION_NAME, userId, "E_MACS_REMCONTL_S", keys.toString());
            throw new EscapeBusinessComponentException();
        }
        Iterator it = ret.iterator();
        MACSAirconRemoteCtrlSetupGetBO row = (MACSAirconRemoteCtrlSetupGetBO) it.next();
        return row.getMacsSeigyosId();
    }

// CWK2-0083SP 削除開始
//    /**
//     * <p>[概 要] 制御依頼グループID取得処理です。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn DBConnection オブジェクト
//     * @param bo 制御依頼情報の取得
//     * @return 制御依頼グループID
//     * @throws SQLException データベースアクセスエラーが発生した場合
//     */
//    private long getSeigyoGid(DBConnection conn, CtrlReqInfoGetBO bo) throws SQLException {
//        long seigyoGid = NullValueConstants.LONG_NULL;
//        if (bo.getRequestCount() > 0 || bo.getConnectionCount() > 0 || bo.getFinCount() > 0) {
//            seigyoGid = bo.getSeigyoGid();
//        } else {
//            seigyoGid = OracleSequenceGenerator.nextLongValue(conn, "A_SEIGYO_GID_SEQ");
//        }
//        return seigyoGid;
//    }
// CWK2-0083SP 削除終了

    /**
     * <p>[概 要] 制御依頼グループID取得チェック処理です。</p>
     * <p>[詳 細] 制御依頼Enから制御依頼グループIDを検索し、存在しない場合は新たに取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP 対応により追加。</p>
     * @param conn DBConnection オブジェクト
     * @param youkyukId 要求管理ID
     * @param sotiId 装置ID
     * @param userId ユーザID
     * @return 制御依頼グループID、同一装置情報有無フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long[] getSeigyoGidCheck(DBConnection conn, long  youkyukId,
            String sotiId, String userId) throws SQLException {

        long seigyoGid = NullValueConstants.LONG_NULL;

        SelectClause select = new SelectClause();
        HintClause hint = new HintClause();
        WhereClause where = new WhereClause();
        select.column("A_SEIGYO_GID");
        hint.setComment(HINT_SEL);
        where.longColumn("A_YOUKYUK_ID").equal(youkyukId);
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        ArrayList list = (ArrayList)SimpleSQLExecuter.select(conn, "E_SEIGYO_REQ", select, where, hint);

        if (list.size() > 0) {
            HashMap map = (HashMap) list.get(0);
            seigyoGid = ((Number)map.get("A_SEIGYO_GID")).longValue();

            return new long[]{seigyoGid, 1};
        } else {
            seigyoGid = OracleSequenceGenerator.nextLongValue(conn, "A_SEIGYO_GID_SEQ");

            return new long[]{seigyoGid, 0};
        }
    }

    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index インデックス
     * @return ゾーン番号
     */
    private String getZoneNo(int index) {
        String zoneNo = null;
        switch (index) {
            case 1:
                zoneNo = ZoneNoConstants.ZONE1;
                break;
            case 2:
                zoneNo = ZoneNoConstants.ZONE2;
                break;
            case 3:
                zoneNo = ZoneNoConstants.ZONE3;
                break;
            case 4:
                zoneNo = ZoneNoConstants.ZONE4;
                break;
            case 5:
                zoneNo = ZoneNoConstants.ZONE5;
                break;
            default:
                if (MHH.isDebug()) {
                    MHH.debug("想定外！" + this.getClass().getName());
                }
        }
        return zoneNo;
    }

    /**
     * <p>[概 要] 制御依頼情報実行処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param seigyoGid 制御依頼グループID
     * @param sotiId 監視装置ID
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 通信サーバ特定処理に失敗した場合
     * @throws BusinessComponentException 通信サーバ特定処理に失敗した場合
     */
    private void actionCtrlReqActBC(DBConnection conn, long seigyoGid, String sotiId, BusinessComponentContext context)
                    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        CtrlReqActBO paramBo = new CtrlReqActBO(req);
        paramBo.setSeigyoGid(seigyoGid);

        context.put(CtrlReqActBO.PARAM_KEY, paramBo);

        // 制御依頼実行処理の実行
        CtrlReqActBC bc = new CtrlReqActBC(context);
        bc.action();

        // CWK2-0083SP 追加開始
        // 制御依頼情報（不要）の削除を行う。
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.longColumn("A_SEIGYO_GID").notEqual(seigyoGid);
        SimpleSQLExecuter.delete(conn, "E_SEIGYO_REQ", where, hint);
        // CWK2-0083SP 追加終了
    }

    /**
     * <p>[概 要] 温度取得の次の要求を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP 対応により追加。</p>
     * @param conn DBConnection オブジェクト
     * @param seigyoGid 制御依頼グループID
     * @return 温度設定値取得の次要求時間
     * @throws SQLException DBアクセスエラー
     */
    private String getNextRequest(DBConnection conn, long seigyoGid)
                    throws SQLException {

        ArrayList list = null;
        String mdt = null;

        SelectClause select = new SelectClause();
        HintClause hint = new HintClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        select.column("A_SEIGYO_MDT");
        hint.setComment(HINT_SEL);
        where.longColumn("A_SEIGYO_GID").equal(seigyoGid);
        where.intColumn("A_CONTL_KBN").equal(ContlKbnCdConstants.TEMPT_GET);
        where.intColumn("A_IRAI_STS_CD").equal(IraiStsCdConstants.CONNECTION);
        order.column("A_SEIGYO_MDT");

        list = (ArrayList)SimpleSQLExecuter.select(conn, "E_SEIGYO_REQ", select, where, order, hint);
        if (list.size() > 0) {
            HashMap mdtData = (HashMap) list.get(0);    // 1レコード目を取得
            mdt = ((String)mdtData.get("A_SEIGYO_MDT")).trim();
        }
        return mdt;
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
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        RemoteCtrlLogUtil.writeEndLog(FUNCTION_NAME, req.getUserId());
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
 * $Log: CommServerSpecifyBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
