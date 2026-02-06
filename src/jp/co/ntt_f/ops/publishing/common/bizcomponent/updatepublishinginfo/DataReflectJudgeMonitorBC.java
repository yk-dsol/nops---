package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ反映中判定処理（監視・統制端末）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0169MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/07 西田 淳 初版
 * @see AbstractDataReflectJudgeBC
 */
public final class DataReflectJudgeMonitorBC extends AbstractDataReflectJudgeBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectJudgeMonitorBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映中判定処理（監視・統制端末）";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(DataReflectJudgeMonitorBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected DataReflectJudgeMonitorBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    protected DataReflectJudgeMonitorBC(BusinessComponentContext componentContext) {
        super(componentContext);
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
    protected int judge(DataReflectJudgeBO judgeBO)
        throws BusinessComponentException, EscapeBusinessComponentException {
        // 監視、統制の場合は常に処理継続可能です。
        return DataReflectJudgeBO.Result.CONTINUE;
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
    protected int findDataReflectUpdating(DataReflectJudgeBO judgeBO)
        throws BusinessComponentException, EscapeBusinessComponentException {
        return 0;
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
 * $Log: DataReflectJudgeMonitorBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */