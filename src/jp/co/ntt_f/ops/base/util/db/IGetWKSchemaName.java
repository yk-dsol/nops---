package jp.co.ntt_f.ops.base.util.db;

/**
 * <p>[概 要] WK差分スキーマ名、設備監視スキーマ名を取得するインターフェイスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/09 III-V1-5-1 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ 初版
 */
public interface IGetWKSchemaName {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id$";

    /**
     * <p>[概 要] スキーマ名取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     */
    void getWKSchemaName(DBConnection conn);
}

/*
 * $Log$
 */