package jp.co.ntt_f.ops.client.common.transitioncontrol;


/**
 * <p>[概 要] 対応基本辺り、1画面しか開けない画面の起動状態を管理するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/19 CWK2-0048 PT2対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/19 和泉 龍 初版
 */
final class SupportBasicStatManage extends AbstractLongStatManage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicStatManage.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportBasicStatManage() {
    }

    /**
     * <p>[概 要] 生成判定に使用するデータから、
     *            生成判定に使用する項目の値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param data 生成判定に使用するデータ
     * @return 生成判定に使用する項目の値
     * @throws NotSupportedException 生成判定に使用する項目取得に失敗した場合
     */
    long getData(ITransitionControlData data) throws NotSupportedException {
        return data.getSupportBasicId();
    }
}

/*
 * $Log: SupportBasicStatManage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */