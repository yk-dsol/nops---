package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 蓄電池名称情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class StrgbatNmInfo implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StrgbatNmInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 蓄電池名称です。
     */
    private String battNm = null;

    /**
     * 蓄電池号器です。
     */
    private int battGoki = 0;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public StrgbatNmInfo() {

    }


    /**
     * <p>[概 要] 蓄電池名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池名称
     */
    public String getBattNm() {

        return battNm;
    }


    /**
     * <p>[概 要] 蓄電池名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBattNm 蓄電池名称
     */
    public void setBattNm(String newBattNm) {

        battNm = newBattNm;
    }


    /**
     * <p>[概 要] 蓄電池号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池号器
     */
    public int getBattGoki() {

        return battGoki;
    }


    /**
     * <p>[概 要] 蓄電池号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBattGoki 蓄電池号器
     */
    public void setBattGoki(int newBattGoki) {

        battGoki = newBattGoki;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index インデックス
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();
        sb.append("battNm[" + index + "] = ");
        sb.append(battNm);
        sb.append(", battGoki[" + index + "] = ");
        sb.append(battGoki);
        return sb.toString();
    }

}

/*
 * $Log: StrgbatNmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

