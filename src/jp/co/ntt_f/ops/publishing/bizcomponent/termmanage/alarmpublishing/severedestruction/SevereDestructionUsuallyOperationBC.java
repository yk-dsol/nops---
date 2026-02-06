package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.SQLException;
import java.util.List;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;

/**
 * <p>[概 要] 激甚処理機能コンポーネントクラスです。</p>
 * <p>[詳 細] 激甚フラグ更新要求の値が０の場合に、このコンポーネントクラスが呼び出されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/4/11 CWK2-0054SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2006/4/11 戸谷 孝太郎 CWK2-0054SI4 バグ修正
 * @see AbstractSevereDestructionBC
 */
public final class SevereDestructionUsuallyOperationBC extends AbstractSevereDestructionBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionUsuallyOperationBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SevereDestructionUsuallyOperationBC() {
    }

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SevereDestructionUsuallyOperationBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 激甚フラグ更新要求の値が０の場合</p>
     * <p>        の処理を管理します。</p>
     * <p>[詳 細] 激甚フラグ更新→配信情報取得→端末配信→ビル削除→端末配信→ピンポイント、新設中削除を行います。</p>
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
            // 端末配信（激甚フラグ更新要求）
            sendUpdSvreFlgRequest(context, set);
            // ビル削除情報取得
            List billList = getDeleteBillList(context, set);
            // 端末配信（削除要求）
            sendDeleteRequest(context, billList);
            // 切り戻し・引き渡し中の場合
            if (getBeforeSvreFlg() == GekijinFlgConstants.RETURN_DELIVERY) {
                // 端末配信（多発警報設定解除）
                sendManyMaskCancel(context, set);

            //CWK2-0054SI4 修正開始
//            }
            // 切り戻し・引き取り中の場合
            } else if (getBeforeSvreFlg() == GekijinFlgConstants.RETURN_RECEIPT) {
                // 初期ロード依頼
                initLoadRequest(context, set);
            }
            //CWK2-0054SI4 修正終了

            // ピンポイント、新設中設備設定、新設中設備設定スナップ削除処理
            deletePinSinsetu(context);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
}

/*
 * $Log: SevereDestructionUsuallyOperationBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */