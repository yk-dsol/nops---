package jp.co.ntt_f.ops.client.common.gui.menu;


/**
 * <p>[概 要] Ｐ－ＣＡＤ・ＣＡＤ情報表示受取パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface ICADInfoDispCP {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ICADInfoDispCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    IExternalSystemUrlCallBack getExternalSystemUrlCallBack();

}

/*
 * $Log: ICADInfoDispCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */