package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電解除警報発生件数検索用ビルID情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class PowerfailRestAlarmSrchBilBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailRestAlarmSrchBilBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 自ビルIDです。
     */
    private String thisBilId = null;

    /**
     * 電力共有親ビルIDです。
     */
    private String comElecBilId = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailRestAlarmSrchBilBO() {
        super();
    }


    /**
     * <p>[概 要] 自ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルID
     */
    public String getThisBilId() {
        return thisBilId;
    }

    /**
     * <p>[概 要] 自ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newThisBilId 自ビルID
     */
    public void setThisBilId(String newThisBilId) {
        this.thisBilId = newThisBilId;
    }

    /**
     * <p>[概 要] 電力共有親ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力共有親ビルID
     */
    public String getComElecBilId() {
        return comElecBilId;
    }

    /**
     * <p>[概 要] 電力共有親ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComElecBilId 電力共有親ビルID
     */
    public void setComElecBilId(String newComElecBilId) {
        this.comElecBilId = newComElecBilId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("PowerfailRestAlarmSrchBilBO = {");
        sb.append("thisBilId = ").append(thisBilId);          // 自ビルID
        sb.append(", comElecBilId = ").append(comElecBilId);  // 電力共有親ビルID
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: PowerfailRestAlarmSrchBilBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
