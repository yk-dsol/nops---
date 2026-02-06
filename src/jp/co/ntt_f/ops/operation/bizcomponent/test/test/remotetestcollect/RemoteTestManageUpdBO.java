package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 遠隔試験監視更新情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class RemoteTestManageUpdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestManageUpdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 試験状態CD1(更新値)です。
     */
    private int updSknjisCd1 = NullValueConstants.INT_NULL;

    /**
     * 試験状態CD2(更新値)です。
     */
    private int updSknjisCd2 = NullValueConstants.INT_NULL;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

    /**
     * 診断情報有無フラグです。
     */
    private int sindanumFlg = NullValueConstants.INT_NULL;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * 遠隔試験管理IDです。
     */
    private long ensknId = NullValueConstants.LONG_NULL;

    /**
     * 試験状態CD1(条件)です。
     */
    private int whereSknjisCd1 = NullValueConstants.INT_NULL;

    /**
     * 試験状態CD2(条件)です。
     */
    private int whereSknjisCd2 = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestManageUpdBO() {
    }

    /**
     * <p>[概 要] 試験状態CD1(更新値)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態CD1(更新値)
     */
    public int getUpdSknjisCd1() {
        return updSknjisCd1;
    }

    /**
     * <p>[概 要] 試験状態CD1(更新値)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdSknjisCd1 試験状態CD1(更新値)
     */
    public void setUpdSknjisCd1(int newUpdSknjisCd1) {
        updSknjisCd1 = newUpdSknjisCd1;
    }

    /**
     * <p>[概 要] 試験状態CD2(更新値)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態CD2(更新値)
     */
    public int getUpdSknjisCd2() {
        return updSknjisCd2;
    }

    /**
     * <p>[概 要] 試験状態CD2(更新値)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdSknjisCd2 試験状態CD2(更新値)
     */
    public void setUpdSknjisCd2(int newUpdSknjisCd2) {
        updSknjisCd2 = newUpdSknjisCd2;
    }

    /**
     * <p>[概 要] 診断グループ識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {
        return shindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {
        shindanG = newShindanG;
    }

    /**
     * <p>[概 要] 診断情報有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報有無フラグ
     */
    public int getSindanumFlg() {
        return sindanumFlg;
    }

    /**
     * <p>[概 要] 診断情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanumFlg 診断情報有無フラグ
     */
    public void setSindanumFlg(int newSindanumFlg) {
        sindanumFlg = newSindanumFlg;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 遠隔試験管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験管理ID
     */
    public long getEnsknId() {
        return ensknId;
    }

    /**
     * <p>[概 要] 遠隔試験管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsknId 遠隔試験管理ID
     */
    public void setEnsknId(long newEnsknId) {
        ensknId = newEnsknId;
    }

    /**
     * <p>[概 要] 試験状態CD1(条件)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態CD1(条件)
     */
    public int getWhereSknjisCd1() {
        return whereSknjisCd1;
    }

    /**
     * <p>[概 要] 試験状態CD1(条件)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newWhereSknjisCd1 試験状態CD1(条件)
     */
    public void setWhereSknjisCd1(int newWhereSknjisCd1) {
        whereSknjisCd1 = newWhereSknjisCd1;
    }

    /**
     * <p>[概 要] 試験状態CD2(条件)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態CD2(条件)
     */
    public int getWhereSknjisCd2() {
        return whereSknjisCd2;
    }

    /**
     * <p>[概 要] 試験状態CD2(条件)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newWhereSknjisCd2 試験状態CD2(条件)
     */
    public void setWhereSknjisCd2(int newWhereSknjisCd2) {
        whereSknjisCd2 = newWhereSknjisCd2;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("updSknjisCd1 = ");
        sb.append(updSknjisCd1);
        sb.append(", updSknjisCd2 = ");
        sb.append(updSknjisCd2);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", sindanumFlg = ");
        sb.append(sindanumFlg);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append(", ensknId = ");
        sb.append(ensknId);
        sb.append(", whereSknjisCd1 = ");
        sb.append(whereSknjisCd1);
        sb.append(", whereSknjisCd2 = ");
        sb.append(whereSknjisCd2);

        return sb.toString();

    }
}

/*
 * $Log: RemoteTestManageUpdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */