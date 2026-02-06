package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 東西OPC状態テーブル格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松村 康右
 */
public final class EwOpcBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EwOpcBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 激甚状態です。
     */
    private int gekijinFlg = NullValueConstants.INT_NULL;

    /**
     * 高負荷フラグです。
     */
    private int kouhukaFlg = NullValueConstants.INT_NULL;

    /**
     * ユーザーIDです。
     */
    private String userId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EwOpcBO() {
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 激甚状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態
     */
    public int getGekijinFlg() {
       return gekijinFlg;
    }

    /**
     * <p>[概 要] 高負荷フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 高負荷フラグ
     */
    public int getKouhukaFlg() {
       return kouhukaFlg;
    }

    /**
     * <p>[概 要] ユーザーＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザーＩＤ
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 激甚状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGekijinFlg 激甚状態
     */
    public void setGekijinFlg(int newGekijinFlg) {
        this.gekijinFlg = newGekijinFlg;
    }

    /**
     * <p>[概 要] 高負荷フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKouhukaFlg 高負荷フラグ
     */
    public void setKouhukaFlg(int newKouhukaFlg) {
        this.kouhukaFlg = newKouhukaFlg;
    }

    /**
     * <p>[概 要] ユーザーＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザーＩＤ
     */
    public void setUserId(String newUserId) {
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", gekijinFlg = ");
        sb.append(gekijinFlg);
        sb.append(", kouhukaFlg = ");
        sb.append(kouhukaFlg);
        sb.append(", userId = ");
        sb.append(userId);

        return sb.toString();
    }
}

/*
 * $Log: EwOpcBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
