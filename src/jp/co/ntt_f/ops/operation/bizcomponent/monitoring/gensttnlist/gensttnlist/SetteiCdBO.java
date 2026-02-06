package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.gensttnlist.gensttnlist;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設定状況CD格納クラスです。</p>
 * <p>[詳 細] お客様用監視設備資産管理会社En、および対象設定用監視設備資産管理会社Enの設定状況CDを格納するクラスです。</p>
 * <p>[備 考] BC、DAOクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public class SetteiCdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetteiCdBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 設定状況CDカウント数です。
     */
    private int countSetteiCd;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetteiCdBO() {
    }

    /**
     * <p>[概 要] 設定状況CDカウント数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCountSetteiCd 設定状況CDカウント数
     */
    public void setcountSetteiCd(int newCountSetteiCd) {
        countSetteiCd = newCountSetteiCd;
    }

    /**
     * <p>[概 要] 設定状況CDカウント数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定状況CDカウント数
     */
    public int getCountSetteiCd() {
        return countSetteiCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("setteiCd = ");
        sb.append(countSetteiCd);

        return sb.toString();
    }

}

/*
 * $Log: SetteiCdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */