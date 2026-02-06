package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測管理ID削除応答電文の繰り返し部です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public class RegIntMeasManageIdDeleteReplyGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageIdDeleteReplyGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定間隔計測管理IDです。
     */
    private long teikanKid = NullValueConstants.LONG_NULL;

    /**
     * 処理結果です。
     */
    private int procResult = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 定間隔計測管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測管理ID
     */
    public long getTeikanKid() {
        return teikanKid;
    }

    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public int getProcResult() {
        return procResult;
    }

    /**
     * <p>[概 要] 定間隔計測管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikanKid 定間隔計測管理ID
     */
    public void setTeikanKid(long newTeikanKid) {
        this.teikanKid = newTeikanKid;
    }

    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcResult 処理結果
     */
    public void setProcResult(int newProcResult) {
        this.procResult = newProcResult;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("teikanKid = ");
        sb.append(teikanKid);
        sb.append(", procResult = ");
        sb.append(procResult);

        return sb.toString();
    }

}

/*
 * $Log: RegIntMeasManageIdDeleteReplyGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */