package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.finalization;

import java.util.Hashtable;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;

/**
 * <p>[概 要] C/S間通信の初期処理、終了処理を行うクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/15 CWK2-0089SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/2/15 大藪 有理 CWK2-0089SI3 リソース改善
 */
public final class NotificationManagerFinalizer implements IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationManagerFinalizer.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        BusinessComponentContext context = new BusinessComponentContext();
        IBusinessComponent bt = new NotificationFinalizerBT(context);

        try {
            bt.action();
        } catch (EscapeBusinessComponentException escEx) {

            //CWK2-0089SI3 修正開始
            String executorName = bt.getFunctionName();
            throw new ComwareAppInitFinException(executorName + " throws EscapeBusinessComponentException");
            //CWK2-0089SI3 修正終了

        } catch (BusinessComponentException bizEx) {

            String executorName = bt.getFunctionName();
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(executorName, null, bizEx);
            logHelper.writeLog();
            throw new ComwareAppInitFinException(executorName + " throws BusinessComponentException");

        } catch (Exception ex) {
            throw new ComwareAppInitFinException(
                ex, "Business component was aborted");
        }
    }

}

/*
 * $Log: NotificationManagerFinalizer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */