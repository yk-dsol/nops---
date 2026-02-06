package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;

/**
 * <p>[概 要] 警報確認、及び警報履歴に登録・更新呼び出しトランザクションです。</p>
 * <p>[詳 細] 警報確認、及び警報履歴に登録・更新トランザクション呼び出しを担うクラスです。</p>
 * <p>[備 考] シナリオクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class ConfirmAlarmEntryOrUpdBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmEntryOrUpdBT.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認非同期処理呼出し処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmEntryOrUpdBT() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ConfirmAlarmEntryOrUpdBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] トランザクションのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // 警報確認非同期処理呼出し処理BC実行
            ConfirmAlarmEntryOrUpdBC confirmAlarmEntryOrUpdBC = new ConfirmAlarmEntryOrUpdBC(context);
            confirmAlarmEntryOrUpdBC.action();
        } catch (EscapeBusinessComponentException escEx) {
            throw escEx;
        } catch (BusinessComponentException bcEx) {
            throw bcEx;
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
 * $Log: ConfirmAlarmEntryOrUpdBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

