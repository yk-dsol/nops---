package jp.co.ntt_f.ops.client.common.util.misc;

/**
 * <p>[概 要] 特異情報表示連携機能の表示処理を呼び出します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/05 v3_2-365 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/05 米谷 幸城 初版
 */
public final class SpecialtyInfoDispUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpecialtyInfoDispUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SpecialtyInfoDispUtil() {
    }

    /**
     * <p>[概 要] 指定された入力パラメータで特異情報管理機能の表示処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqKind 要求種別
     * @param opcDistingCd 東西ＯＰＣ識別ＣＤ
     * @param dispTargetKey 表示対象キー１
     */
    public static void specialtyInfoDisp(String reqKind, String opcDistingCd, String dispTargetKey) {

        //  特異情報管理機能の表示処理を開始
        SpecialtyInfoDispBroker broker = SpecialtyInfoDispBroker.getInstance();
        broker.callSpecialtyInfoDisp(reqKind, opcDistingCd, dispTargetKey);
    }
}

/*
 * $Log: SpecialtyInfoDispUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
