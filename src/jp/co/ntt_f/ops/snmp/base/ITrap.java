package jp.co.ntt_f.ops.snmp.base;

/**
 * <p>[概 要] Trap処理クラスのインタフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Parts 6.3, Westhawk's SNMP stack 4.13</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public interface ITrap {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ITrap.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] Trap受信時の処理を実行します。</p>
     * <p>[詳 細] 受け取ったTrap結果から、集計処理または送受信処理を要求します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param response SNMP送受信結果
     */
    void trapReceipt(InfoResponseBO response);
}

/*
 * $Log: ITrap.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
