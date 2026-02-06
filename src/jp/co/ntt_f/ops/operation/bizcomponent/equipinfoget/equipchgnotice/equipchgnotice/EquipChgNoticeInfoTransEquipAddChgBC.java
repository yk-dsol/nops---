package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 設備変更通知情報転送装置追加・変更ビジネスコンポーネントです。</p>
 * <p>[詳 細] 設備変更通知情報転送装置追加・変更を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public class EquipChgNoticeInfoTransEquipAddChgBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipChgNoticeInfoTransEquipAddChgBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = EquipChgNoticeConstants.FUNCTION_NAME_XFER;

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = EquipChgNoticeConstants.FUNCTION_ID;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipChgNoticeInfoTransEquipAddChgBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "EquipChgNoticeInfoTransEquipAddChgBC";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipChgNoticeInfoTransEquipAddChgBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipChgNoticeInfoTransEquipAddChgBC(BusinessComponentContext context) {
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
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 設備変更通知情報転送装置追加・削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 設備変更通知情報転送装置追加・削除処理に失敗した場合
     * @throws EscapeBusinessComponentException 設備変更通知情報転送装置追加・削除処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // センタ接続装置追加依頼電文
        CenterConnectEquipAddBO recvBO = (CenterConnectEquipAddBO) context
                                .get(CenterConnectEquipAddBO.PARAM_KEY);
        try {
            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 情報転送装置ビル定間隔要求中取得
            InfoTransEquipBilRegIntReqDuringGetBO regIntReqGetBO
                                    = new InfoTransEquipBilRegIntReqDuringGetBO();
            regIntReqGetBO.setXferRid(recvBO.getRirekilId());
            regIntReqGetBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置ビル定間隔要求中取得 条件：" + regIntReqGetBO.toString());
            }

            InfoTransEquipBilRegIntReqDuringGetDAO regIntReqGetDAO
                                    = new InfoTransEquipBilRegIntReqDuringGetDAO(null);

            // 件数
            int bilCount = ((InfoTransEquipBilRegIntReqDuringGetBO) ((List) regIntReqGetDAO
                            .select(conn, regIntReqGetBO)).get(0)).getCount();

            if (bilCount > 0) {
                // 対象ビルで定間隔計中の場合
                if (MHH.isDebug()) {
                    MHH.debug("定間隔計中 count： " + bilCount);
                }

                // 定間隔要求中取得
                RegIntReqDuringGetBO reqGetBO
                                        = new RegIntReqDuringGetBO();
                reqGetBO.setXferRid(recvBO.getRirekilId());
                reqGetBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
                if (MHH.isDebug()) {
                    MHH.debug("定間隔要求中取得 条件：" + reqGetBO.toString());
                }

                RegIntReqDuringGetDAO reqGetDAO
                                        = new RegIntReqDuringGetDAO(null);

                // 件数
                int infoCount = ((RegIntReqDuringGetBO) ((List) reqGetDAO
                                .select(conn, reqGetBO)).get(0)).getCount();

                if (infoCount == 0) {
                    // 対象情報転送装置が定間隔計測中でない場合
                    if (MHH.isDebug()) {
                        MHH.debug("対象情報転送装置は定間隔計測中ではありません。");
                    }

                    // 情報転送装置要求管理情報取得
                    InfoTransEquipReqManageInfoGetBO reqManageGetBO
                    = new InfoTransEquipReqManageInfoGetBO();
                    reqManageGetBO.setXferRid(recvBO.getRirekilId());
                    reqManageGetBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                    reqManageGetBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
                    if (MHH.isDebug()) {
                        MHH.debug("情報転送装置要求管理情報取得 条件：" + reqManageGetBO.toString());
                    }

                    InfoTransEquipReqManageInfoGetDAO reqManageGetDAO
                    = new InfoTransEquipReqManageInfoGetDAO(null);

                    // 検索結果は1レコードのみ
                    List reqManageGetList = (List) reqManageGetDAO.select(conn, reqManageGetBO);
                    if (!reqManageGetList.isEmpty()) {

                        InfoTransEquipReqManageInfoGetBO rsltBO
                        = (InfoTransEquipReqManageInfoGetBO) reqManageGetList.get(0);
                        if (MHH.isDebug()) {
                            MHH.debug("テーブル取得内容：" + rsltBO.toString());
                        }

                        // 重複ビルかどうかのチェック
                        BilReqInfoBO bilInfoBO = ((BilReqInfoBO) context.get(BilReqInfoBO.PARAM_KEY));
                        // ビル要求情報を取得
                        if (bilInfoBO == null) {
                            bilInfoBO = new BilReqInfoBO();
                        }
                        boolean repeatFlg = false;
                        for (int i = 0; i < bilInfoBO.getGroupNum(); i++) {
                            // すでに設定されているビル ID を取得
                            String billId = bilInfoBO.getGroupList()[i].getBillId();

                            if (rsltBO.getBillId().equals(billId)) {
                                repeatFlg = true;
                            }
                        }

                        // 重複ビルでなければ、対象ビル ID 、要求管理情報を設定する
                        if (!repeatFlg) {
                            if (MHH.isDebug()) {
                                MHH.debug("重複ビルではありません。要求管理情報を設定します。");
                            }
                            // ビル要求情報を設定
                            BilReqInfoGroup group = new BilReqInfoGroup();
                            group.setBillId(rsltBO.getBillId());
                            group.setGamenId(rsltBO.getGamenId());
                            group.setSessionId(rsltBO.getSessionId());
                            group.setHwebFlg(rsltBO.getHwebFlg());
                            group.setUserId(rsltBO.getUserId());
                            group.setTermId(rsltBO.getTermId());
                            group.setIpAddress(rsltBO.getIpAddress());

                            // 新しい配列
                            BilReqInfoGroup[] newGroupList = new BilReqInfoGroup[bilInfoBO
                                                                                 .getGroupNum() + 1];
                            if (bilInfoBO.getGroupNum() > 0) {
                                // すでに取得されている要求管理情報をコピー
                                System.arraycopy(bilInfoBO.getGroupList(), 0, newGroupList,
                                                0, bilInfoBO.getGroupNum());
                            }
                            // 新規に取得した要求管理情報を追加
                            newGroupList[bilInfoBO.getGroupNum()] = group;

                            bilInfoBO.setGroupList(newGroupList);
                            if (MHH.isDebug()) {
                                MHH.debug("ビル要求情報：" + bilInfoBO.toString());
                            }
                            // コンテキストにセット
                            context.put(BilReqInfoBO.PARAM_KEY, bilInfoBO);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
 * $Log: EquipChgNoticeInfoTransEquipAddChgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */