package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.SQLException;
import java.util.List;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeKtermKoAreaBC;
//CWK2-0230PT 修正開始
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.rmi.severe.SevereDestructionContextConstants;
import jp.co.ntt_f.ops.publishing.mdb.termmanage.alarmpublishing.severedestruction.SevereDestructionSevereOperationBO;
//CWK2-0230PT 修正終了

/**
 * <p>[概 要] 激甚処理機能コンポーネントクラスです。</p>
 * <p>[詳 細] 前状態激甚フラグの値が２でかつ激甚フラグ更新要求の値が１の場合に
 *            このコンポーネントクラスが呼び出されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/4/10 CWK2-0230PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2006/4/10 戸谷 孝太郎 CWK2-0230PT バグ修正
 * @see AbstractSevereDestructionBC
 */
public final class SevereDestructionSevereOperationBC extends AbstractSevereDestructionBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionSevereOperationBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SevereDestructionSevereOperationBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SevereDestructionSevereOperationBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 前状態激甚フラグの値が２でかつ激甚フラグ更新要求の値が１の場合</p>
     * <p>        の処理を管理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws EscapeBusinessComponentException, BusinessComponentException {

        try {
            //CWK2-0230PT 修正開始
//            // ループカウントチェック
//            if (!checkLoopCount(context)) {
//                throw new EscapeBusinessComponentException();
//            }

            // コンテキストを編集
            editBusinessComponentContext(context);
            //CWK2-0230PT 修正終了

            // 初期処理
            init(context);
            // フラグ更新処理
            updateRecoverSvreFlg(context);
            // 配信情報取得
            Set set = getPublishInfo();
            //CWK2-0230PT 修正開始
            // ビル削除情報取得
            List billList = getDeleteBillList(context, set);
            // 端末配信（削除要求）
            sendDeleteRequest(context, billList);
            //CWK2-0230PT 修正終了
            // 端末配信
            sendUpdSvreFlgRequest(context, set);
            // 監視端末用配信情報更新処理
            RemakeKtermKoAreaBC remarkCompornent = new RemakeKtermKoAreaBC(context);
            remarkCompornent.action();
            // ビル設備情報配信
            publishBillEquipInfo(context, set);
            //CWK2-0230PT 修正開始
//            // ビル削除情報取得
//            List billList = getDeleteBillList(context, set);
//            // 端末配信（削除要求）
//            sendDeleteRequest(context, billList);
            //CWK2-0230PT 修正終了

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] ビジネスコンポーネントのコンテキストを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
   　* <p>[履 歴] CWK2-0230PT 対応により追加。</p>
     * @param context ビジネスコンポーネントのコンテキスト
     */
    private void editBusinessComponentContext(BusinessComponentContext context) {

        SevereDestructionSevereOperationBO reqMessage
            = (SevereDestructionSevereOperationBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        context.put(IBusinessComponent.GEKIJIN_FLG_KEY, new Integer(reqMessage.getSvreFlag()));
        context.put(SevereDestructionContextConstants.USER_ID_KEY, reqMessage.getUserId());
    }
}

/*
 * $Log: SevereDestructionSevereOperationBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */