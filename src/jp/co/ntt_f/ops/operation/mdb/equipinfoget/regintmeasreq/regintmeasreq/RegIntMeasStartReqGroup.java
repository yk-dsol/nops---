package jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測開始要求電文の繰り返し部です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public class RegIntMeasStartReqGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasStartReqGroup.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 「未要求」を表す定間隔計測状態種別です。
     */
    public static final int STAT_YET = 0;

    /**
     * 「要求中」を表す定間隔計測状態種別です。
     */
    public static final int STAT_MIDST = 1;

    /**
     * 定間隔計測状態種別です。
     */
    private int statKind = NullValueConstants.INT_NULL;

    /**
     * 定間隔計測管理IDです。
     */
    private long teikanKid = NullValueConstants.LONG_NULL;

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * <p>[概 要] 定間隔計測状態種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測状態種別
     */
    public int getStatKind() {
        return statKind;
    }

    /**
     * <p>[概 要] 定間隔計測状態種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStatKind 定間隔計測状態種別
     */
    public void setStatKind(int newStatKind) {
        statKind = newStatKind;
    }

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
     * <p>[概 要] 定間隔計測管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikanKid 定間隔計測管理ID
     */
    public void setTeikanKid(long newTeikanKid) {
        teikanKid = newTeikanKid;
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        sb.append("statKind = ");
        sb.append(statKind);
        sb.append(", teikanKid = ");
        sb.append(teikanKid);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: RegIntMeasStartReqGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */