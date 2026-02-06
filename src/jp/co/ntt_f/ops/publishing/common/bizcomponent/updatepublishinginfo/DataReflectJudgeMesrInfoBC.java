package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// 故障管理ID:0000550 削除開始
//import jp.co.ntt_f.ops.common.constants.TermManageFunctionIdConstants;
//import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// 故障管理ID:0000550 削除終了
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ反映中判定処理（災対・情報表示・お客様監視端末）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0169MA 対応により追加。
 *            2010/04/14 故障管理ID:0000550 対応。</p>
 * <p>Copyright(c) 2006,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2006/09/07 西田 淳 初版
 * @author 2010/04/14 方 頴慧 故障管理ID:0000550 修正
 * @see AbstractDataReflectJudgeBC
 */
public final class DataReflectJudgeMesrInfoBC extends AbstractDataReflectJudgeBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectJudgeMesrInfoBC.java,v 1.3 2017/06/26 10:01:52 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映中判定処理（災対・情報表示・お客様監視端末）";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(DataReflectJudgeMesrInfoBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected DataReflectJudgeMesrInfoBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    protected DataReflectJudgeMesrInfoBC(BusinessComponentContext componentContext) {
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

        // 故障管理ID:0000550 削除開始
        //int userkbnCd = judgeBO.getUserkbnCd();
        // 災対端末
        //if (userkbnCd == UserDivCdConstants.RESCUE_TERMINAL_USER) {
        //    return DataReflectJudgeBO.Result.CONTINUE;
        //}
        // 故障管理ID:0000550 削除終了
        UserBO userBO = findUser(judgeBO);
        judgeBO.setUserBO(userBO);
        // 故障管理ID:0000550 削除開始
        //if (TermManageFunctionIdConstants.SETUP_MONITOR_AREA_MESR_INFO_CUST_TERM.equals(judgeBO.getFunctionId())
        //        || TermManageFunctionIdConstants.SETUP_ALARM_CONFIRM_MESR_INFO_CUST_TERM.equals(judgeBO.getFunctionId())) {
        // 故障管理ID:0000550 削除終了
        int count = findDataReflectUpdating(judgeBO);
        if (MHH.isDebug()) {
             MHH.debug("データ反映中件数" + count);
        }
        if (count > 0) {
            return DataReflectJudgeBO.Result.CANCEL;
        }
        // 故障管理ID:0000550 削除開始
        //}
        // 故障管理ID:0000550 削除終了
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
        ISelectDataAccessObject dao = new SelectDataReflectUpdatingDAO(getFunctionName(), null);
        int count = 0;
        try {
            // 自OPCのデータ反映中検索
            List result;
            // 全国端末の場合
            if (judgeBO.getUserBO().getSitenCd() == PublishingConstants.DB_INT_NULL) {
                // 激甚運用中は正スキーマと副スキーマを使用。
                if (PublishingUtil.isSvreOpretion()) {
                    // プライマリ
                    judgeBO.setSchema(
                            DataSourceControllerProxy.getInstance().getPrimarySchema() + ".");
                    judgeBO.setDbLinkUseFlg(false);
                    result = (List)dao.select(conn, judgeBO);
                    count = ((Integer)result.get(0)).intValue();

                    // セカンダリ
                    judgeBO.setSchema(
                            DataSourceControllerProxy.getInstance().getSecondarySchema() + ".");
                    judgeBO.setDbLinkUseFlg(false);
                    result = (List)dao.select(conn, judgeBO);
                    count += ((Integer)result.get(0)).intValue();
                // 通常運用中は自サイトとリモートサイトを使用。
                } else {
                    // 自サイト
                    judgeBO.setSchema("");
                    judgeBO.setDbLinkUseFlg(false);
                    result = (List)dao.select(conn, judgeBO);
                    count = ((Integer)result.get(0)).intValue();

                    // リモートサイト
                    judgeBO.setSchema("");
                    judgeBO.setDbLinkUseFlg(true);
                    result = (List)dao.select(conn, judgeBO);
                    count += ((Integer)result.get(0)).intValue();
                }
            // 全国端末以外の場合
            } else {
                // 通常・激甚運用共に、端末の接続OPCを元に無修飾でテーブルから取得。
                judgeBO.setSchema("");
                judgeBO.setDbLinkUseFlg(false);
                result = (List)dao.select(conn, judgeBO);
                count = ((Integer)result.get(0)).intValue();
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return count;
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
 * $Log: DataReflectJudgeMesrInfoBC.java,v $
 * Revision 1.3  2017/06/26 10:01:52  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */