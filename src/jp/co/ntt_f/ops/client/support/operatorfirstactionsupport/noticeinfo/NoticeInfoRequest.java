package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] アラーム通知画面表示リクエストクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2008/01/15 v3_2-35 新規
 *            2008/04/09  CW32-0441SI 修正。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/15 方 頴慧 初版
 * @author 2008/04/09 方 頴慧  CW32-0441SI 修正
 */
public class NoticeInfoRequest {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoRequest.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面再表示呼び出し元（受信表示）です。
     */
    public static final int RECIVE_DISP = 1;

    /**
     * 画面再表示呼び出し元（受信表示）です。
     */
    public static final int CONFIRM_DISP = 2;
    /**
     * 画面再表示呼び出し元フラグ
     */
    private int flag = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFlag　呼び出し元フラグ
     */
    public NoticeInfoRequest(int newFlag) {
        this.flag = newFlag;
    }

    /**
     * <p>[概 要] アラーム通知画面を表示為実行です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void execute() {
        // アラーム通知画面へイベントディスパッチする。
        NoticeInfoCL.getInstance().eventDispatched(flag);
    }

    /**
     * <p>[概 要] 呼び出し元フラグ取得です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/04/09 CW32-0441SI 新規</p>
     * @return flag　呼び出し元フラグ
     */
    public int getFlag() {
        return flag;
    }

    /**
     * <p>[概 要] 呼び出し元フラグ設定です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/04/09 CW32-0441SI 新規</p>
     * @param newFlag　呼び出し元フラグ
     */
    public void setFlag(int newFlag) {
        this.flag = newFlag;
    }

}
/*
 * $Log: NoticeInfoRequest.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */