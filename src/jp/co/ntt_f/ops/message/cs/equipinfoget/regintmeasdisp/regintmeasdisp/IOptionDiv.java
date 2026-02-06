package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

/**
 * <p>[概 要] オプション区分を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IOptionDiv {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IOptionDiv.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * オプション区分（ビル検索）を表します。
     */
    int OPTION_BILL = 1;

    /**
     * オプション区分（バーコード番号検索）を表します。
     */
    int OPTION_BARCODE = 2;

    /**
     * オプション区分（他画面起動）を表します。
     */
    int OPTION_OTHER = 3;


    /**
     * <p>[概 要] オプション区分を返します。</p>
     * <p>[詳 細] オプション区分には以下の値が設定されます。
     * <UL><LI>ビル検索 <CODE>IOptionDiv.OPTION_BILL</CODE></LI>
     * <LI>バーコード番号検索 <CODE>IOptionDiv.OPTION_BARCODE</CODE></LI>
     * <LI>他画面起動 <CODE>IOptionDiv.OPTION_OTHER</CODE></LI>
     * </UL></p>
     * <p>[備 考] 特にありません。</p>
     * @return オプション区分
     */
    int getOptionDiv();
}

/*
 * $Log: IOptionDiv.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */