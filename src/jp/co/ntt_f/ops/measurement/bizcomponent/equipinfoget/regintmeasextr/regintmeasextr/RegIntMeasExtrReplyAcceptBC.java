package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.regintmeasextr.regintmeasextr;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.RegIntMeasCollectStartReplyBO;
import jp.co.ntt_f.ops.message.eis.node.group.RegIntMeasCollectStartReplyGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測採取応答受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RegIntMeasExtrReplyAcceptBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasExtrReplyAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = RegIntMeasExtrConstants.FUNCTION_NAME_REPLY;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasExtrReplyAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasExtrReplyAcceptBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 定間隔計測採取応答受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定間隔計測採取応答受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測採取応答受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 定間隔計測収集開始応答電文取得
        RegIntMeasCollectStartReplyBO recvBO = (RegIntMeasCollectStartReplyBO)
                                                context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            RegIntMeasValUpdDAO updDAO = new RegIntMeasValUpdDAO(recvBO.getUserId());

            // 定間隔計測値更新情報設定
            RegIntMeasValUpdBO updBO = new RegIntMeasValUpdBO();
            updBO.setBillId(recvBO.getBillId().getValue());
            updBO.setRecUpdateId(recvBO.getPersonalUserId().getValue() == null
                 ? RegIntMeasExtrConstants.FUNCTION_ID : recvBO.getPersonalUserId().getValue());

            // 情報転送装置IDごとに処理
            for (int i = 0, groupCnt = recvBO.getGroupList().size(); i < groupCnt; i++) {

                RegIntMeasCollectStartReplyGroup group
                         = (RegIntMeasCollectStartReplyGroup)recvBO.getGroupList().get(i);

                if (group.getErrCd().isNoSuchRe()) {
                    // エラーコードが「該当REなし」の場合
                    // 計測値エラーコードに「計測端子なし」を設定
                    updBO.setKeisokuErrCd(KeisokuErrCdConstants.NO_MEASUREMENT_TERMINAL);

                    // 情報転送装置ID
                    updBO.setXferId(group.getXferId().getValue());

                    // 定間隔計測値更新
                    updDAO.update(conn, updBO, true);
                }

            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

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
}

/*
 * $Log: RegIntMeasExtrReplyAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
