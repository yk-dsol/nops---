package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;
// CWK2-0051PT3 削除開始
//import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
// CWK2-0051PT3 削除終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// 故障管理ID:0000230 追加行
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
// CWK2-0051PT3 削除開始
//import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// CWK2-0051PT3 削除終了
import jp.co.ntt_f.ops.message.eis.node.RegIntMeasCollectStartReqBO;
import jp.co.ntt_f.ops.message.eis.node.group.RegIntMeasCollectStartReqGroup;
import jp.co.ntt_f.ops.message.eis.node.group.RegIntMeasCollectStartReqGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.ChgNoticeFlag;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq.RegIntMeasStartReqBO;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq.RegIntMeasStartReqGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定間隔計測開始要求受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/19 CWK2-0137 SI4 対応。</p>
 * <p>[履 歴] 2006/08/09 CWK2-0051 PT3 対応。</p>
 * <p>[履 歴] 2006/09/21 CWK2-0112 FC2 対応。</p>
 * <p>[履 歴] 2006/10/04 CWK2-0147 FC2 対応。</p>
 * <p>[履 歴] 2008/05/02 故障管理ID:0000230 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/04/19 藤本 薫 CWK2-0137 SI4 バグ修正
 * @author 2006/08/09 野崎 啓史 CWK2-0051 PT3 故障対応
 * @author 2006/09/21 野崎 啓史 CWK2-0112 FC2 故障対応
 * @author 2006/10/04 野崎 啓史 CWK2-0147 FC2 故障対応
 * @author 2008/05/02 原口 雅則 故障管理ID:0000230 対応
 */
public final class RegIntMeasStartReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasStartReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = RegIntMeasReqConstants.FUNCTION_NAME_START;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RegIntMeasStartReqAcceptBC";

    /**
     * 設備変更通知機能の機能IDです。
     */
    private static final String EQUIP_CHG_NOTICE_FUNCTION_ID = "C1101";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasStartReqAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RegIntMeasStartReqAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeStartLog(FUNCTION_NAME, req.getUserId());
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeEndLog(FUNCTION_NAME, req.getUserId());
    }

    /**
     * <p>[概 要] 定間隔計測開始要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 定間隔計測開始要求電文取得
        RegIntMeasStartReqBO recvBO = (RegIntMeasStartReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // RE装置を処理
            executeRe(conn, recvBO);

            // SNMP装置を処理
            executeSnmp(conn, recvBO);

        } catch (SQLException e) {
            // データベース異常
            // ※ログはMDBで出力
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] RE装置の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO 定間隔計測開始要求電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeRe(DBConnection conn, RegIntMeasStartReqBO recvBO) throws SQLException {

        // 「未要求」の情報転送装置リスト
        List xferList = new ArrayList();
        // 全情報転送装置リスト
        List allXferList = new ArrayList();
        // すべて「要求中」かどうか
        boolean isRequesting = true;

        for (int i = 0; i < recvBO.getGroupNum(); i++) {
            RegIntMeasStartReqGroup group = recvBO.getGroupList()[i];
            String xferId = group.getXferId();
            if (xferId != null && !xferId.equals("")) {
                // 全情報転送装置リストに追加
                allXferList.add(xferId);
                if (group.getStatKind() == RegIntMeasStartReqGroup.STAT_YET) {
                    // 定間隔計測状態種別が「未要求」の情報転送装置ID
                    xferList.add(xferId);
                }
                if (group.getStatKind() != RegIntMeasStartReqGroup.STAT_MIDST) {
                    // 定間隔計測状態種別「要求中」以外が存在する場合
                    isRequesting = false;
                }
            }
        }

        if (allXferList.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("RE装置なし");
            }
            return;
        }

        if (!xferList.isEmpty()) {

            // 監視装置情報取得
            MonitorEquipGetBO monitorBO = new MonitorEquipGetBO();
            monitorBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            monitorBO.setEquipList(xferList);       // 「未要求」の情報転送装置のみ
            monitorBO.setIsSnmp(false);
            MonitorEquipGetDAO monitorDAO = new MonitorEquipGetDAO(recvBO.getUserId());
            Iterator it = monitorDAO.select(conn, monitorBO).iterator();

            // レコード更新者
            String recUpdateId = RegIntMeasReqCommonUtil.getRecUpdateId(recvBO.getPersonalUserId());

            // 監視装置ごとに処理
            while (it.hasNext()) {

                // 監視装置情報を取得
                MonitorEquipGetBO record = (MonitorEquipGetBO)it.next();
                // 定間隔計測管理IDを定間隔計測開始要求電文から取得して設定
                record.setTeikanKid(searchTeikanKid(recvBO.getGroupList(), record.getXferId(), false));

                if (MHH.isDebug()) {
                    MHH.debug("監視装置情報：" + record);
                }

                // 計測端子数取得
                int termCnt = countMeasTerm(conn, record.getXferId(), record.getSotiId());
                if (MHH.isDebug()) {
                    MHH.debug("計測端子数：" + termCnt);
                }

                // 定間隔計測値テーブル登録
                insertRegIntMeasValue(conn, record, termCnt, recUpdateId);

            }
        }

        // 故障管理ID:0000230 追加開始
        // 電文送信前にコミットを行い、定間隔計測値テーブルを確定させる
        conn.commit();
        // 故障管理ID:0000230 追加終了

        // 情報転送装置情報取得
        InfoTransEquipInfoGetBO infoBO = new InfoTransEquipInfoGetBO();
        infoBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        infoBO.setBillId(recvBO.getBillId());
        infoBO.setXferList(allXferList);        // 全情報転送装置

        InfoTransEquipInfoGetDAO infoDAO = new InfoTransEquipInfoGetDAO(recvBO.getUserId());
        Iterator it = infoDAO.select(conn, infoBO).iterator();

        // CWK2-0137 SI4 削除行
        // String prevCenterDivId = null;                             // 一つ前のセンタ装置接続ID
        RegIntMeasCollectStartReqGroupList groupList
                      = new RegIntMeasCollectStartReqGroupList();  // 繰り返し部のリスト

        while (it.hasNext()) {

            InfoTransEquipInfoGetBO record = (InfoTransEquipInfoGetBO)it.next();

            if (MHH.isDebug()) {
                MHH.debug("情報転送装置情報：" + record);
            }

            // CWK2-0137 SI4 修正開始
            // String centerDivId = record.getCenterDivId();
            // if (prevCenterDivId != null && !centerDivId.equals(prevCenterDivId)) {
            //     // 最初のレコードでなく、一つ前のセンタ接続装置IDと異なる場合
            //     // 一つ前までの要求を送信
            //     if (!groupList.isEmpty()) {
            //         // 電文送信
            //         sendRegIntMeasCollectStartReqBO (conn, recvBO, prevCenterDivId, groupList, isRequesting);
            //         // 繰り返し部リストを新たに生成
            //         groupList = new RegIntMeasCollectStartReqGroupList();
            //     }
            // }

            // // 一つ前のセンタ接続装置IDとして保持
            // prevCenterDivId = centerDivId;
            // // 電文の繰り返しリストに追加
            // addGroupList(groupList, record);

            // if (record.getUmFlg() == InfoTransEquipInfoGetBO.UMFLG_ON) {
            //     // ビル跨りがある情報転送装置
            //     // 電文送信
            //     sendRegIntMeasCollectStartReqBO(conn, recvBO, centerDivId, groupList, isRequesting);
            //     // 繰り返し部リストを新たに生成
            //     groupList = new RegIntMeasCollectStartReqGroupList();

            //     continue;
            // }

            // if (!it.hasNext()) {
            //     // 最後のレコードの場合
            //     // 電文送信
            //     sendRegIntMeasCollectStartReqBO(conn, recvBO, centerDivId, groupList, isRequesting);
            // }

            // 電文の繰り返しリストに追加
            addGroupList(groupList, record);
            sendRegIntMeasCollectStartReqBO(conn, recvBO, record.getCenterDivId(), groupList, isRequesting);
            // 繰り返し部リストを新たに生成
            groupList = new RegIntMeasCollectStartReqGroupList();
            // CWK2-0137 SI4 修正終了
        }
    }

    /**
     * <p>[概 要] SNMP装置の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO 定間隔計測開始要求電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeSnmp(DBConnection conn, RegIntMeasStartReqBO recvBO) throws SQLException {

        // 「未要求」の監視装置リスト
        List sotiList = new ArrayList();

        for (int i = 0; i < recvBO.getGroupNum(); i++) {
            RegIntMeasStartReqGroup group = recvBO.getGroupList()[i];
            String sotiId = group.getSotiId();
            if (sotiId != null && !sotiId.equals("")) {
                if (group.getStatKind() == RegIntMeasStartReqGroup.STAT_YET) {
                    // 定間隔計測状態種別が「未要求」の監視装置ID
                    sotiList.add(sotiId);
                }
            }
        }

        if (sotiList.isEmpty()) {
            // 「未要求」の監視装置がない場合は処理終了
            if (MHH.isDebug()) {
                MHH.debug("未要求のSNMP装置なし");
            }
            return;
        }

        // 監視装置情報取得
        MonitorEquipGetBO monitorBO = new MonitorEquipGetBO();
        monitorBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        monitorBO.setEquipList(sotiList);
        monitorBO.setIsSnmp(true);
        MonitorEquipGetDAO monitorDAO = new MonitorEquipGetDAO(recvBO.getUserId());
        Iterator it = monitorDAO.select(conn, monitorBO).iterator();

        // レコード更新者
        String recUpdateId = RegIntMeasReqCommonUtil.getRecUpdateId(recvBO.getPersonalUserId());

        // 監視装置ごとに処理
        while (it.hasNext()) {

            // 監視装置情報を取得
            MonitorEquipGetBO record = (MonitorEquipGetBO)it.next();
            // 定間隔計測管理IDを定間隔計測開始要求電文から取得して設定
            record.setTeikanKid(searchTeikanKid(recvBO.getGroupList(), record.getSotiId(), true));

            if (MHH.isDebug()) {
                MHH.debug("監視装置情報：" + record);
            }

            // 計測端子数取得
            int termCnt = countMeasTerm(conn, record.getSotiId());
            if (MHH.isDebug()) {
                MHH.debug("計測端子数：" + termCnt);
            }

            // 定間隔計測値テーブル登録
            insertRegIntMeasValue(conn, record, termCnt, recUpdateId);

        }
    }

    /**
     * <p>[概 要] 指定された情報転送装置の定間隔計測管理IDを返します。</p>
     * <p>[詳 細] RE装置の場合は情報転送装置ID、SNMP装置の場合は監視装置IDをキーに
     *            定間隔計測開始要求電文から定間隔計測管理IDを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupList 定間隔計測開始要求電文繰り返し部のリスト
     * @param equipId 検索する情報転送装置IDまたは監視装置ID
     * @param isSnmp SNMP装置の場合はtrue、RE装置の場合はfalse
     * @return 定間隔計測管理ID
     */
    private long searchTeikanKid(RegIntMeasStartReqGroup[] groupList, String equipId, boolean isSnmp) {

        long teikanKid = NullValueConstants.LONG_NULL;

        for (int i = 0; i < groupList.length; i++) {
            // 繰り返し部を取得
            RegIntMeasStartReqGroup group = groupList[i];
            String groupEquipId = !isSnmp ? group.getXferId() : group.getSotiId();
            if (equipId != null && equipId.equals(groupEquipId)) {
                // 指定された装置IDと一致
                teikanKid = group.getTeikanKid();
                break;
            }
        }

        // 一致した定間隔計測管理IDを返す
        return teikanKid;
    }

    /**
     * <p>[概 要] 定間隔計測収集開始要求電文繰り返し部のリストに繰り返し部を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupList 定間隔計測収集開始要求電文繰り返し部のリスト
     * @param equipBO 情報転送装置情報
     */
    private void addGroupList(RegIntMeasCollectStartReqGroupList groupList, InfoTransEquipInfoGetBO equipBO) {

        // 定間隔計測収集開始要求電文繰り返し部
        RegIntMeasCollectStartReqGroup group = new RegIntMeasCollectStartReqGroup();

        // 情報転送装置ID
        group.setXferId(new XferId(equipBO.getXferId()));
        // 情報転送装置UA番号
        group.setXferuaNo(new XferuaNo((short)equipBO.getXferuaNo()));

        // 繰り返し部のリストに追加
        groupList.add(group);
    }

    /**
     * <p>[概 要] 定間隔計測収集開始要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 定間隔計測開始要求電文
     * @param centerDivId センタ接続装置ID
     * @param groupList 定間隔計測収集開始要求電文繰り返し部
     * @param isRequesting すべて「要求中」かどうか
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void sendRegIntMeasCollectStartReqBO (DBConnection conn, RegIntMeasStartReqBO recvBO,
                                    String centerDivId, RegIntMeasCollectStartReqGroupList groupList,
                                    boolean isRequesting) throws SQLException {

        // 定間隔計測収集開始要求電文
        RegIntMeasCollectStartReqBO sendBO = new RegIntMeasCollectStartReqBO();

        // ヘッダ部
        // ※クライアントID、送信元IPアドレス、総電文長は、基盤側で設定
        sendBO.setOpcSbtCd(new OpcSbtCd(recvBO.getOpcSbtCd()));
        sendBO.setEisUserId(new EisUserId(recvBO.getUserId()));
        sendBO.setPersonalUserId(new EisUserId(recvBO.getPersonalUserId()));
        sendBO.setPersonalUserName(new UserName(recvBO.getPersonalUserName()));
        sendBO.setCompanyNm(new CompanyNm(recvBO.getCompanyNm()));
        sendBO.setBusyoNm(new BusyoNm(recvBO.getBusyoNm()));
        sendBO.setTermId(new TermId(recvBO.getTermId()));
        sendBO.setUserKbnCd(new UserKbnCd(recvBO.getUserKbnCd()));
        sendBO.setSenderFunctionId(new SenderFunctionId(RegIntMeasReqConstants.FUNCTION_ID));
        sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        // ビルID
        sendBO.setBillId(new BillId(recvBO.getBillId()));
        // センタ接続装置ID
        sendBO.setCenterDivId(new CenterDivId(centerDivId));
        // 変更通知フラグ
        ChgNoticeFlag chgNoticeFlag;
        if (recvBO.getSenderFunctionId().equals(EQUIP_CHG_NOTICE_FUNCTION_ID)) {
            // 設備変更有(設備変更通知機能からの起動時)
            chgNoticeFlag = ChgNoticeFlag.ON;
        } else {
            // 設備変更無
            chgNoticeFlag = ChgNoticeFlag.OFF;
        }
        sendBO.setChgNoticeFlag(chgNoticeFlag);
        // 繰り返し部
        sendBO.setGroupList(groupList);

        // 情報転送装置に対応した定間隔計測管理IDを取得
        long[] teikanKids = new long[groupList.size()];
        for (int i = 0; i < groupList.size(); i++) {
            teikanKids[i] = searchTeikanKid(recvBO.getGroupList(),
                           ((RegIntMeasCollectStartReqGroup)groupList.get(i)).getXferId().getValue(), false);
        }

        // 通信サーバのIPアドレスを取得
        // 故障管理ID:0000230 修正行
        //String ipAddress = MediationServerResolver.resolveByCenterDivId(conn, centerDivId);
        String ipAddress = MediationServerResolver.resolveByCenterDivId(conn, centerDivId, PathFlgConstants.CONNECT);

        // CWK2-0147FC2 追加開始
        if (ipAddress == null) {
            // 定間隔計測値更新
            UpdateClause updClause = new UpdateClause();
            updClause.intColumn("A_KEISOKU_ERR_CD").setValue(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
            WhereClause where = new WhereClause();
            where.longColumn("A_TEIKAN_KID").in(teikanKids);
            where.intColumn("A_KEISOKU_ERR_CD").in(new int[]{KeisokuErrCdConstants.INITIAL_VALUE,
                                                              KeisokuErrCdConstants.NORMAL});
            HintClause hint = new HintClause();
            hint.setComment(DBUtil.createUpdHintComment(PG_NAME));
            SimpleSQLExecuter.update(conn, "E_TEIKAN", updClause, where, hint, true);
            RegIntMeasReqLogUtil.writeWarnLogNoMediationServerIp(FUNCTION_NAME, recvBO.getUserId(), centerDivId);
            return;
        }
        // CWK2-0147FC2 追加終了


        try {

            // 電文送信
            sendMessage(ipAddress, sendBO);

            // 送信正常の場合
            if (!isRequesting) {
                // 「要求中」以外が存在する場合
                // 定間隔計測タイムアウト通知
                RegIntMeasTimeoutNoticeBO noticeBO = new RegIntMeasTimeoutNoticeBO();
                noticeBO.setOpcSbtCd(recvBO.getOpcSbtCd());
                noticeBO.setUserId(recvBO.getPersonalUserId());
                noticeBO.setTeikanKids(teikanKids);
                // タイマ管理機能へ設定
                RegIntMeasReqCommonUtil.scheduleTimeoutNotice(conn, noticeBO);
            }

        } catch (ComwareEisConnectionException e) {
            // 送信異常の場合

            if (MHH.isDebug()) {
                MHH.debug("送信異常");
            }

            // 定間隔計測値更新
            UpdateClause updClause = new UpdateClause();
            updClause.intColumn("A_KEISOKU_ERR_CD").setValue(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
            WhereClause where = new WhereClause();
            where.longColumn("A_TEIKAN_KID").in(teikanKids);
            where.intColumn("A_KEISOKU_ERR_CD").in(new int[]{KeisokuErrCdConstants.INITIAL_VALUE,
                                                              KeisokuErrCdConstants.NORMAL});
            HintClause hint = new HintClause();
            hint.setComment(DBUtil.createUpdHintComment(PG_NAME));
            SimpleSQLExecuter.update(conn, "E_TEIKAN", updClause, where, hint, true);

            // 致命的エラーログ出力
            // CWK2-0112FC2 修正行
            //RegIntMeasReqLogUtil.writeFatalLogComm(FUNCTION_NAME, recvBO.getUserId(), e);
            RegIntMeasReqLogUtil.writeWarningLogComm(FUNCTION_NAME, recvBO.getUserId(), e);

            // CWK2-0051PT3 削除開始
            //// 汎用コードマスタから定間隔計測タイマ設定値：再要求開始時間間隔を取得
            //int seconds = MultipurpCodeManager.getTimerProperty
            //                (conn, MultipurpCodeManager.REGINTMEAS_TIMER_VALUE,
            //                 RegIntMeasReqConstants.CODE_AGEIN_REQ, MultipurpCodeManager.CODE_PROP1,
            //                 RegIntMeasReqConstants.DEFAULT_AGEIN_REQ);

            //// 定間隔計測再要求作成
            //RegIntMeasAgainReqBO reqBO = new RegIntMeasAgainReqBO();
            //reqBO.setOpcSbtCd(recvBO.getOpcSbtCd());
            //reqBO.setUserId(recvBO.getPersonalUserId());
            //reqBO.setRegIntMeasCollectStartReqBO(sendBO);
            //reqBO.setTeikanKids(teikanKids);

            //// タイマ管理機能へ設定
            //RegIntMeasReqCommonUtil.schedule(conn, new RegIntMeasAgainReqBT(), reqBO,
            //                               new SimpleTimeSpan(0, 0, 0, seconds), true);
            // CWK2-0051PT3 削除終了

            // ロールバックは行わないため、例外はスローしない
        }

    }

    /**
     * <p>[概 要] 定間隔計測値テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 装置群CDは、監視装置テーブルではNULL許可項目ですが、定間隔計測値テーブル
     *            ではNOT NULL項目のため、NULL対応はしていません。</p>
     * @param conn DBコネクション
     * @param equipBO 監視装置情報
     * @param measTermCnt 計測端子数
     * @param updateId レコード更新者
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertRegIntMeasValue(DBConnection conn, MonitorEquipGetBO equipBO,
                                         int measTermCnt, String updateId) throws SQLException {

        InsertClause insClause = new InsertClause();

        // 定間隔計測値IDをシーケンスから取得
        long teikanId = OracleSequenceGenerator.nextLongValue(conn, "A_TEIKAN_ID_SEQ");

        insClause.longColumn("A_TEIKAN_ID").setValue(teikanId);
        insClause.longColumn("A_TEIKAN_KID").setValue(equipBO.getTeikanKid());
        insClause.stringColumn("A_BILL_ID").setValue(equipBO.getBillId());
        insClause.stringColumn("A_BILL_NM").setValue(equipBO.getBillNm());
        insClause.intColumn("A_FLOOR_CD").setValue(equipBO.getFloorCd());
        insClause.stringColumn("A_FLOOR_NM").setValue(equipBO.getFloorNm());
        insClause.stringColumn("A_SOTI_ID").setValue(equipBO.getSotiId());
        insClause.stringColumn("A_SOT_NM1").setValue(equipBO.getSotNm1());
        insClause.stringColumn("A_SOT_NM2").setValue(equipBO.getSotNm2());
        insClause.intColumn("A_GOKI").setValue(equipBO.getGoki());
        insClause.intColumn("A_SOTIGN_CD").setValue(equipBO.getSotignCd());  // ※[備 考]参照
        insClause.stringColumn("A_SOTIGN_NM").setValue(equipBO.getSotignNm());
        insClause.intColumn("A_SISNKAI_CD").setValue(equipBO.getSisnkaiCd());
        insClause.stringColumn("A_SISNKAI_NM").setValue(equipBO.getSisnkaiNm());
        insClause.intColumn("A_SISNJGSH_CD").setValue(equipBO.getSisnjgshCd());
        insClause.stringColumn("A_SISNJGSH_NM").setValue(equipBO.getSisnjgshNm());
        insClause.intColumn("A_KEISOKU_CD").setNull();
        insClause.stringColumn("A_KEISOKU_NM").setNull();
        insClause.intColumn("A_KEISOKUTANSISBT_CD").setNull();
        insClause.intColumn("A_KEISOKUTANI_CD").setNull();
        insClause.stringColumn("A_KEISOKUTANI_NM").setNull();
        insClause.stringColumn("A_KYOKUSEI").setNull();
        insClause.timestampColumn("A_TIME").setSysdate();
        insClause.bigDecimalColumn("A_KEISOKU").setNull();
        if (measTermCnt == 0) {
            // 計測端子なしの場合
            insClause.intColumn("A_KEISOKU_ERR_CD").setValue(KeisokuErrCdConstants.NO_MEASUREMENT_TERMINAL);
        } else {
            // 計測端子ありの場合
            insClause.intColumn("A_KEISOKU_ERR_CD").setValue(KeisokuErrCdConstants.INITIAL_VALUE);
        }
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(updateId);
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PG_NAME));
        // SQL発行
        SimpleSQLExecuter.insert(conn, "E_TEIKAN", insClause, hint);

    }

    /**
     * <p>[概 要] 監視装置の計測端子数を取得して返します。</p>
     * <p>[詳 細] 情報転送装置IDが設定されている場合は、情報転送装置IDと監視装置IDを条件に、
     *            設定されていない場合は、監視装置IDを条件に計測テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param xferId 情報転送装置ID
     * @param sotiId 監視装置ID
     * @return 計測端子数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int countMeasTerm(DBConnection conn, String xferId, String sotiId) throws SQLException {

        WhereClause where = new WhereClause();
        if (xferId != null) {
            where.stringColumn("A_XFER_ID").equal(xferId);    // 情報転送装置ID
        }
        where.stringColumn("A_SOTI_ID").equal(sotiId);    // 監視装置ID

        HintClause hint = new HintClause();
        hint.setAccessPath("INDEX(E_KEISOKU E_KEISOKU_N2)");
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        return SimpleSQLExecuter.selectCount(conn, "E_KEISOKU", where, hint);
    }

    /**
     * <p>[概 要] 監視装置の計測端子数を取得して返します。</p>
     * <p>[詳 細] 監視装置IDを条件に計測テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 計測端子数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int countMeasTerm(DBConnection conn, String sotiId) throws SQLException {

        return countMeasTerm(conn, null, sotiId);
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
 * $Log: RegIntMeasStartReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
