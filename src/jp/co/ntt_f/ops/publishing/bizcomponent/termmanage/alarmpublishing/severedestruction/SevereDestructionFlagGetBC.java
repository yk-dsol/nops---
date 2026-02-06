package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// III-V1-5-1 追加開始
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
// III-V1-5-1 追加終了
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.severedestruction.SvreFlagStateBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;

//III-V1-5-1 追加行
import java.sql.SQLException;

/**
 * <p>[概 要] 激甚フラグ取得コンポーネントクラスです。</p>
 * <p>[詳 細] 激甚フラグ管理クラスから激甚フラグを取得し、返します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/05 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 大藪 有理
 * @author 2017/06/05 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBC
 */
public final class SevereDestructionFlagGetBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionFlagGetBC.java,v 1.4 2017/06/19 03:56:26 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "激甚状態要求処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SevereDestructionFlagGetBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SevereDestructionFlagGetBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 激甚フラグ取得処理を実行します。</p>
     * <p>[詳 細] DBから激甚フラグを取得し、激甚フラグ管理クラスに渡します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        SvreFlagStateBO bo = (SvreFlagStateBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        SevereDestructionManager manager = SevereDestructionManager.getInstance();
        bo.setGekijinFlg(manager.getGekijinFlg());
        //  III-V1-5-1 追加開始
        IDataSourceController dsc = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        try {
            conn = dsc.getPrimaryDBConnection();
            int osflg = OperatingSiteStateManager.getOperatingSiteFlg(conn);
            bo.setOperatingSiteFlg(osflg);
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(FUNCTION_NAME, e);
        } finally {
          if (conn != null) {
              try {
                  conn.close();
              } catch (SQLException closeEx) {
                  WarningLogHelper logHelper = new WarningLogHelper();
                  logHelper.setException(closeEx);
                  logHelper.writeLog();
              }
          }
      }
        //  III-V1-5-1 追加終了  
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);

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
 * $Log: SevereDestructionFlagGetBC.java,v $
 * Revision 1.4  2017/06/19 03:56:26  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 初期ロード関連.xlsのNo.35の反映
 *
 */