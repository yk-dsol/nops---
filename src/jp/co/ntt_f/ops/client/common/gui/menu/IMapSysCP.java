package jp.co.ntt_f.ops.client.common.gui.menu;

/**
 * <p>[概 要] 地図情報表示システムの受取パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6</p>
 * <p>[履 歴] 2012/06/18 II-V1-5-7 変更</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 */
public interface IMapSysCP {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IMapSysCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // II-V1-5-7 追加開始
    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    IExternalSystemUrlCallBack getExternalSystemUrlCallBack();
    // II-V1-5-7 追加終了

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId();
}

/*
 * $Log: IMapSysCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */