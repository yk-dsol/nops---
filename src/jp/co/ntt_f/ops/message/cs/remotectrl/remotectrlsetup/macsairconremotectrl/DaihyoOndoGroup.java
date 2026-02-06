package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.io.Serializable;


/**
 * <p>[概 要] 代表点温度情報クラスです。</p>
 * <p>[詳 細] 代表点温度情報の繰り返し部です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public class DaihyoOndoGroup implements Serializable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DaihyoOndoGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ゾーンです。
     */
    private String zone;

    /**
     * 代表温度です。
     */
    private String daihyoOndo;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DaihyoOndoGroup() {

        super();
    }


    /**
     * <p>[概 要] ゾーンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン
     */
    public String getZone() {

        return zone;
    }


    /**
     * <p>[概 要] ゾーンを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZone ゾーン
     */
    public void setZone(String newZone) {

        zone = newZone;
    }


    /**
     * <p>[概 要] 代表温度を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代表温度
     */
    public String getDaihyoOndo() {

        return daihyoOndo;
    }


    /**
     * <p>[概 要] 代表温度を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDaihyoOndo 代表温度
     */
    public void setDaihyoOndo(String newDaihyoOndo) {

        daihyoOndo = newDaihyoOndo;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 配列添字
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();

        sb.append("zone[" + index + "] = ");
        sb.append(zone);
        sb.append(", daihyoOndo[" + index + "] = ");
        sb.append(daihyoOndo);

        return sb.toString();

    }
}
/*
 * $Log: DaihyoOndoGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
