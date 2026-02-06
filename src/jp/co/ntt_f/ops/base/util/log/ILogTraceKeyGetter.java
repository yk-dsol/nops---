package jp.co.ntt_f.ops.base.util.log;

/**
 * <p>[概 要] ログトレースキーの getter をサポートするオブジェクトのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * @author 2006/04/07 重井 真 初版
 */
public interface ILogTraceKeyGetter {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ILogTraceKeyGetter.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] ログトレースキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログトレースキー
     */
    String getLogTraceKey();

}

/*
 * $Log: ILogTraceKeyGetter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
