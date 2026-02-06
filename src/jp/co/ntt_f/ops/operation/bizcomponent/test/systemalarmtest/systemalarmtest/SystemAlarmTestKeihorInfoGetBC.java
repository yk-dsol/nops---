package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.KeihorInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.KeihorInfoGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.KeihorInfoGetReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報履歴情報取得処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
public class SystemAlarmTestKeihorInfoGetBC extends
        AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestKeihorInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(SystemAlarmTestKeihorInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴情報取得処理ビジネスコンポーネント";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public SystemAlarmTestKeihorInfoGetBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 警報履歴情報取得処理を実行します。</p>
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

        // 警報履歴情報取得要求電文取得
        KeihorInfoGetReqMsgBO request = (KeihorInfoGetReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 警報履歴情報取得結果電文生成
        KeihorInfoGetReplyMsgBO response = (KeihorInfoGetReplyMsgBO) request.getResponseMessage();

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // Ｍ系警報履歴情報の取得
            List keihorMKei = getMKeiKeihorInfoGet(conn, request);

            if (!keihorMKei.isEmpty()) {

                KeihorInfoGetBO getBo = (KeihorInfoGetBO) keihorMKei.get(0);

                KeihorInfoBO infoBoMkei = new KeihorInfoBO();
                infoBoMkei.setHeHuFlg(getBo.getHeHuFlg());
                infoBoMkei.setKhafuDt(new Date(getBo.getKhafuDt().getTime()));
                infoBoMkei.setKeihodtSbt(getBo.getKeihodtSbt());
                infoBoMkei.setKeihousbtNm(getBo.getKeihousbtNm());

                response.setKeihorInfoMKei(infoBoMkei);
            }

            if (request.getKanniReId() != null) {

                // Ｂ系警報履歴情報の取得
                List keihorBKei = getBKeiKeihorInfoGet(conn, request);

                if (!keihorBKei.isEmpty()) {

                    KeihorInfoGetBO getBo = (KeihorInfoGetBO) keihorBKei.get(0);

                    KeihorInfoBO infoBoBkei = new KeihorInfoBO();
                    infoBoBkei.setHeHuFlg(getBo.getHeHuFlg());
                    infoBoBkei.setKhafuDt(new Date(getBo.getKhafuDt().getTime()));
                    infoBoBkei.setKeihousbtNm(getBo.getKeihousbtNm());

                    response.setKeihorInfoBKei(infoBoBkei);
                }
            }

            // 処理結果に「正常」を設定する
            response.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, response);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException("SQLException", e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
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
     * <p>[概 要] Ｍ系警報履歴情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 警報履歴情報要求電文
     * @return Ｍ系警報履歴情報
     * @throws SQLException 警報履歴情報の取得に失敗した場合
     */
    private List getMKeiKeihorInfoGet(DBConnection conn, KeihorInfoGetReqMsgBO request)
    throws SQLException {

        // 警報履歴情報取得条件格納クラス
        KeihorInfoGetBO bo = new KeihorInfoGetBO();

        bo.setXferId(request.getXferId());
        bo.setSrchRangeDate(request.getSrchDate());

        MKeiKeihorInfoGetDAO getDao = new MKeiKeihorInfoGetDAO(request.getUserId());
        return (List) getDao.select(conn, bo);
    }

    /**
     * <p>[概 要] Ｂ系警報履歴情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 警報履歴情報要求電文
     * @return Ｂ系警報履歴情報
     * @throws SQLException 警報履歴情報の取得に失敗した場合
     */
    private List getBKeiKeihorInfoGet(DBConnection conn, KeihorInfoGetReqMsgBO request)
    throws SQLException {

        // 警報履歴情報取得条件格納クラス
        KeihorInfoGetBO bo = new KeihorInfoGetBO();

        bo.setKanniReId(request.getKanniReId());
        bo.setSrchRangeDate(request.getSrchDate());

        BKeiKeihorInfoGetDAO getDao = new BKeiKeihorInfoGetDAO(request.getUserId());
        return (List) getDao.select(conn, bo);
    }
}

/*
 * $Log: SystemAlarmTestKeihorInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
