package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.SQLException;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;

/**
 * <p>[概 要] 激甚処理機能コンポーネントクラスです。</p>
 * <p>[詳 細] 前状態激甚フラグの値が１でかつ激甚フラグ更新要求の値が４の場合に
 *            このコンポーネントクラスが呼び出されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @see AbstractSevereDestructionBC
 */
public final class SevereDestructionReturnDeliveryBC extends AbstractSevereDestructionBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionReturnDeliveryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SevereDestructionReturnDeliveryBC() {
    }

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SevereDestructionReturnDeliveryBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 前状態激甚フラグの値が１でかつ激甚フラグ更新要求の値が４の場合</p>
     * <p>        の処理を管理します。</p>
     * <p>[詳 細] 激甚フラグ更新→配信情報取得→端末配信を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // 初期処理
            init(context);
            // フラグ更新処理
            updateRecoverSvreFlg(context);
            // 配信情報取得
            Set set = getPublishInfo();

            if (checkDBCopyServer(context)) {
                // DBLINKフラグを立てる
                dblinkFlg = new Boolean(true);
                // DBコピー
                copyDbData(context, set);
            }
            // 端末配信
            sendUpdSvreFlgRequest(context, set);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
}

/*
 * $Log: SevereDestructionReturnDeliveryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */