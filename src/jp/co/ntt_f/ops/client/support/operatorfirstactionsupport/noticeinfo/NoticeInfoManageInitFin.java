package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.util.Hashtable;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] アラーム通知管理の初期処理及び終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/10  v3_2-35 新規
 *            2008/03/13  CW32-0362 SIバグ修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/10 方 頴慧 初版
 * @author 2008/03/13 山田 直樹 CW32-0362 SIバグ修正
 */
public class NoticeInfoManageInitFin implements IRaspberryInitializer,
        IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoManageInitFin.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(NoticeInfoManageInitFin.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoticeInfoManageInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable に初期設定値を格納しています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW32-0362 SI 変更 </p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        // CW32-0362 SI 追加開始
        NoticeInfoCL noticeInfoList = NoticeInfoCL.getInstance();
        noticeInfoList.setVisible(false);
        // CW32-0362 SI 追加終了
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
        //アラーム通知画面
        NoticeInfoCL noticeInfoList = NoticeInfoCL.getInstance();
        if (noticeInfoList.isVisible()) {
            ClientUtil.setKeepRectangle(noticeInfoList.getFunctionId(), noticeInfoList.getBounds());
            if (MHH.isDebug()) {
                MHH.debug("アラーム通知終了処理");
                MHH.debug("画面位置とサイズ：機能ID[" + noticeInfoList.getFunctionId() + "],"
                        + "位置とサイズ[" + noticeInfoList.getBounds() + "]");
            }
        }
    }
}

/*
 * $Log: NoticeInfoManageInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

