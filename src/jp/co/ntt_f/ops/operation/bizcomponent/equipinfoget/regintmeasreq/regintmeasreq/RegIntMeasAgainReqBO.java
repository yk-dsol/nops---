package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;
import jp.co.ntt_f.ops.message.eis.node.RegIntMeasCollectStartReqBO;

/**
 * <p>[概 要] 定間隔計測再要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RegIntMeasAgainReqBO extends AbstractTimeoutMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasAgainReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定間隔計測収集開始要求電文です。
     */
    private RegIntMeasCollectStartReqBO regIntMeasCollectStartReqBO;

    /**
     * 定間隔計測管理IDです。
     */
    private long[] teikanKids;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasAgainReqBO() {
    }

    /**
     * <p>[概 要] 定間隔計測収集開始要求電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測収集開始要求電文
     */
    public RegIntMeasCollectStartReqBO getRegIntMeasCollectStartReqBO() {
        return regIntMeasCollectStartReqBO;
    }

    /**
     * <p>[概 要] 定間隔計測収集開始要求電文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasCollectStartReqBO 定間隔計測収集開始要求電文
     */
    public void setRegIntMeasCollectStartReqBO(RegIntMeasCollectStartReqBO newRegIntMeasCollectStartReqBO) {
        regIntMeasCollectStartReqBO = newRegIntMeasCollectStartReqBO;
    }

    /**
     * <p>[概 要] 定間隔計測管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測管理ID
     */
    public long[] getTeikanKids() {
        return teikanKids;
    }

    /**
     * <p>[概 要] 定間隔計測管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikanKid 定間隔計測管理ID
     */
    public void setTeikanKids(long[] newTeikanKid) {
        teikanKids = newTeikanKid;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", regIntMeasCollectStartReqBO = ");
        sb.append(regIntMeasCollectStartReqBO);
        sb.append(", teikanKid = ");
        if (teikanKids != null) {
            sb.append("{");
            for (int i = 0; i < teikanKids.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(teikanKids[i]);
            }
            sb.append("}");
        } else {
            sb.append(teikanKids);
        }

        return sb.toString();

    }
}

/*
 * $Log: RegIntMeasAgainReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
