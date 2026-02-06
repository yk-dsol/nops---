package jp.co.ntt_f.ops.client.common.gui.menu;

import java.text.SimpleDateFormat;
import java.util.Date;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 保守支援WebA・作業計画一覧表示受取パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class WorkPlanListDispCP implements IWorkPlanListDispCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WorkPlanListDispCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 日付（YYYYMMDD）です。
     */
    private String ymd;

    /**
     * 外部システムを URL 起動処理の例外及びエラーを通知する対象です。
     */
    private IExternalSystemUrlCallBack externalSystemUrlCallBack;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WorkPlanListDispCP() {

    }


    /**
     * <p>[概 要] 日付（YYYYMMDD）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日付（YYYYMMDD）
     */
    public String getYmd() {

        return ymd;
    }


    /**
     * <p>[概 要] 日付（YYYYMMDD）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYmd 日付（YYYYMMDD）
     */
    public void setYmd(String newYmd) {

        ymd = newYmd;
    }


    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    public IExternalSystemUrlCallBack getExternalSystemUrlCallBack() {

        return externalSystemUrlCallBack;
    }


    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExternalSystemUrlCallBack 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    public void setExternalSystemUrlCallBack(
                    IExternalSystemUrlCallBack newExternalSystemUrlCallBack) {

        externalSystemUrlCallBack = newExternalSystemUrlCallBack;
    }


    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {

        billId = newBillId;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("billId = ");
        sb.append(billId);
        sb.append(", ymd = ");
        sb.append(ymd);
        sb.append(", externalSystemUrlCallBack = ");
        sb.append(externalSystemUrlCallBack);
        return sb.toString();
    }


    /**
     * <p>[概 要] 日時（プリミティブ型の long）を日付（java.lang.String YYYYMMDD）へ変換します。</p>
     * <p>[詳 細] 日時が NullValueConstants.LONG_NULL と等しくなるときは null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date 日時（プリミティブ型の long）
     * @return 日付（YYYYMMDD）
     */
    public static String toYMD(long date) {

        if (date == NullValueConstants.LONG_NULL) {
            return null;
        }
        return toYMD(new Date(date));
    }


    /**
     * <p>[概 要] 日時（java.util.Date）を日付（java.lang.String YYYYMMDD）へ変換します。</p>
     * <p>[詳 細] 日時が null のときは null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date 日時（プリミティブ型の long）
     * @return 日付（YYYYMMDD）
     */
    public static String toYMD(Date date) {

        if (date == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(
                        SsoBrowserLauncher.YMD_FORMAT);
        return simpleDateFormat.format(date);
    }

}

/*
 * $Log: WorkPlanListDispCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */