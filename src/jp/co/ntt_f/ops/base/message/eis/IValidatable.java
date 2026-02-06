package jp.co.ntt_f.ops.base.message.eis;

/**
 * <p>[概 要] 電文、および電文項目が検証可能であることを示します。</p>
 * <p>[詳 細] このインターフェースを実装する電文、および電文項目は内部で保有する
 *            値についての妥当性の検証をサポートします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public interface IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IValidatable.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 内部で保有する値の妥当性を検証します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正しい値なら true、そうでなければ false
     */
    boolean isValid();

}

/*
 * $Log: IValidatable.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
