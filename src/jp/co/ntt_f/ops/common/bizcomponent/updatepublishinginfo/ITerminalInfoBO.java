package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

/**
 * <p>[概 要] 端末情報パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2009/10/5 故障管理ID:0000634 新規。</p>
 * <p>Copyright(c) 2009 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author  2009/10/5 阿部 雄太 初版
 */
public interface ITerminalInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ITerminalInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    String getTermId();

    /**
     * <p>[概 要] DBリンク名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return newDbLinkNm DBリンク名称
     */
    String getDbLinkNm();

    /**
     * <p>[概 要] ユーザ区分コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分コード
     */
    int getUserKbnCd();

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    int getScCd();

}

/*
 * $Log: ITerminalInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */