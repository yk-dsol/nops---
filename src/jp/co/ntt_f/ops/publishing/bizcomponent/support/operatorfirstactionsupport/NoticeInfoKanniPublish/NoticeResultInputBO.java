package jp.co.ntt_f.ops.publishing.bizcomponent.support.operatorfirstactionsupport.NoticeInfoKanniPublish;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム結果入力情報を表現します。</p>
 * <p>[詳 細] 監視タイマ管理機能へタイマ登録依頼をする場合に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/1/15 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/1/15 宮澤 宇寛 初版
 */
public final class NoticeResultInputBO implements IBusinessObject {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeResultInputBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * アラーム対象警報管理IDです。
     */
    private long taisyoID = NullValueConstants.LONG_NULL;

    /**
     * 通知日時です。
     */
    private Timestamp notifyDate = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoticeResultInputBO() {
        super();
    }

    /**
     * <p>[概 要] アラーム対象警報管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taisyoID
     */
    public long getTaisyoID() {
        return taisyoID;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaisyoID 端末管理ＩＤ
     */
    public void setTaisyoID(long newTaisyoID) {
        taisyoID = newTaisyoID;
    }

    /**
     * <p>[概 要] 通知日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ktermSbt
     */
    public Timestamp getnotifyDate() {
        return notifyDate;
    }

    /**
     * <p>[概 要] 通知日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNotifyDate 通知日時
     */
    public void setnotifyDate(Timestamp newNotifyDate) {
        notifyDate = newNotifyDate;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", taisyoID = ");
        sb.append(taisyoID);
        sb.append(", notifyDate = ");
        sb.append(notifyDate);

        return sb.toString();

    }
}

/*
 * $Log: NoticeResultInputBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
