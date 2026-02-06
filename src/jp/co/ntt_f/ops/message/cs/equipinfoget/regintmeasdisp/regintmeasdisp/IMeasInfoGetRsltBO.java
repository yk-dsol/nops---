package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;



/**
 * <p>[概 要] 計測情報取得処理結果を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IMeasInfoGetRsltBO {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IMeasInfoGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] 計測情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasInfoBO 計測情報
     */
    void setMeasInfoBO(MeasInfoBO[] newMeasInfoBO);

}

/*
 * $Log: IMeasInfoGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */