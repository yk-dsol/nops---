package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ反映中判定処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0169MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2006/09/07 西田 淳 初版
 * @see AbstractPublishingBC
 */
public abstract class AbstractDataReflectJudgeBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractDataReflectJudgeBC.java,v 1.3 2017/06/26 10:00:56 chin Exp $";

    /**
     * データベースコネクションです。
     */
    protected DBConnection conn = null;

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映中判定処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AbstractDataReflectJudgeBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractDataReflectJudgeBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    protected AbstractDataReflectJudgeBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] データ反映中判定処理のインスタンスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return データ反映中判定処理のインスタンス
     */
    public static AbstractDataReflectJudgeBC getInstance(BusinessComponentContext context) {
        // データ反映中判定処理入力パラメータ取得
        DataReflectJudgeBO param = (DataReflectJudgeBO)context.get(DataReflectJudgeBO.PARAM_KEY);
        int userkbnCd = param.getUserkbnCd();
        if (userkbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                || userkbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            return new DataReflectJudgeMonitorBC(context);
        }
        if (userkbnCd == UserDivCdConstants.RESCUE_TERMINAL_USER
                || userkbnCd == UserDivCdConstants.INFO_TERMINAL_USER
                || userkbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
            return new DataReflectJudgeMesrInfoBC(context);
        }
        if (userkbnCd == UserDivCdConstants.CUSTOMER_USER) {
            return new DataReflectJudgeCustomerBC(context);
        }
        return null;
    }

    /**
     * <p>[概 要] データ反映中判定処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("★" + getFunctionName() + " 開始>>>>>>>>");
        }

        try {
            // コネクションの取得
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // データ反映中判定処理入力パラメータ取得
            DataReflectJudgeBO param = (DataReflectJudgeBO)context.get(DataReflectJudgeBO.PARAM_KEY);
            if (MHH.isDebug()) {
                MHH.debug("入力パラメータ=[" + param + "]");
            }
            // データ反映中判定処理結果パラメータ取得
            int judge = judge(param);
            param.setDataReflectJudgeResult(judge);
            if (MHH.isDebug()) {
                MHH.debug("結果パラメータ=[" + param + "]");
            }

            // データ反映中判定処理結果格納
            context.put(DataReflectJudgeBO.PARAM_KEY, param);
        } finally {
            if (MHH.isDebug()) {
                MHH.debug("★" + getFunctionName() + " 終了>>>>>>>>");
            }
        }
    }

    /**
     * <p>[概 要] データ反映中判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param judgeBO データ反映中判定処理のパラメータオブジェクト
     * @return 判定結果
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract int judge(DataReflectJudgeBO judgeBO)
        throws BusinessComponentException, EscapeBusinessComponentException;

    /**
     * <p>[概 要] ユーザ検索を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param judgeBO データ反映中判定処理のパラメータオブジェクト
     * @return ユーザ
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected UserBO findUser(DataReflectJudgeBO judgeBO)
        throws BusinessComponentException, EscapeBusinessComponentException {
        ISelectDataAccessObject dao = new SelectUserDAO(getFunctionName(), null);
        UserBO userBO = new UserBO();
        userBO.setTermId(judgeBO.getTermId());
        userBO.setUserkbnCd(judgeBO.getUserkbnCd());
        try {
            List result = (List)dao.select(conn, userBO);
            if (result.size() > 0) {
                return (UserBO)result.get(0);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return null;
    }

    /**
     * <p>[概 要] データ反映中検索を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param judgeBO データ反映中判定処理のパラメータオブジェクト
     * @return データ反映中件数
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract int findDataReflectUpdating(DataReflectJudgeBO judgeBO)
        throws BusinessComponentException, EscapeBusinessComponentException;

}

/*
 * $Log: AbstractDataReflectJudgeBC.java,v $
 * Revision 1.3  2017/06/26 10:00:56  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */