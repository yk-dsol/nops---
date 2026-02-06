package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測値件数格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RegIntMeasValCountBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValCountBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 件数です。
     */
    private int count = NullValueConstants.INT_NULL;

    /**
     * 計測値エラーコードです。
     */
    private int[] keisokuErrCds;

    /**
     * 定間隔計測管理IDです。
     */
    private long[] teikanKid;

    /**
     * タイムアウト時間(秒数)です。
     */
    private int timeout = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasValCountBO() {
    }

    /**
     * <p>[概 要] 件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 件数
     */
    public int getCount() {
        return count;
    }

    /**
     * <p>[概 要] 件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCount 件数
     */
    public void setCount(int newCount) {
        count = newCount;
    }

    /**
     * <p>[概 要] 計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード
     */
    public int[] getKeisokuErrCds() {
        return keisokuErrCds;
    }

    /**
     * <p>[概 要] 計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCds 計測値エラーコード
     */
    public void setKeisokuErrCds(int[] newKeisokuErrCds) {
        keisokuErrCds = newKeisokuErrCds;
    }

    /**
     * <p>[概 要] 定間隔計測管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測管理ID
     */
    public long[] getTeikanKid() {
        return teikanKid;
    }

    /**
     * <p>[概 要] 定間隔計測管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikanKid 定間隔計測管理ID
     */
    public void setTeikanKid(long[] newTeikanKid) {
        teikanKid = newTeikanKid;
    }

    /**
     * <p>[概 要] タイムアウト時間(秒数)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイムアウト時間(秒数)
     */
    public int getTimeout() {
        return timeout;
    }

    /**
     * <p>[概 要] タイムアウト時間(秒数)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimeout タイムアウト時間(秒数)
     */
    public void setTimeout(int newTimeout) {
        timeout = newTimeout;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("count = ");
        sb.append(count);
        sb.append(", keisokuErrCds = ");
        if (keisokuErrCds != null) {
            sb.append("{");
            for (int i = 0; i < keisokuErrCds.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(keisokuErrCds[i]);
            }
            sb.append("}");
        } else {
            sb.append(keisokuErrCds);
        }
        sb.append(", teikanKids = ");
        if (teikanKid != null) {
            sb.append("{");
            for (int i = 0; i < teikanKid.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(teikanKid[i]);
            }
            sb.append("}");
        } else {
            sb.append(teikanKid);
        }
        sb.append(", timeout = ");
        sb.append(timeout);

        return sb.toString();

    }
}

/*
 * $Log: RegIntMeasValCountBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
