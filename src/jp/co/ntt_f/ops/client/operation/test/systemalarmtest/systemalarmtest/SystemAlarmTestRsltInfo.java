package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

/**
 * <p>[概 要] システム警報試験の試験結果を格納するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
final class SystemAlarmTestRsltInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestRsltInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 試験結果 Ｍ系（ＭＪ）です
     */
    private String sknKekkaMjm = null;

    /**
     * 試験結果 Ｍ系（ＭＮ）です
     */
    private String sknKekkaMnm = null;

    /**
     * 試験結果 Ｂ系（ＭＪ）です
     */
    private String sknKekkaMjb = null;

    /**
     * 試験結果 Ｂ系（ＭＮ）です
     */
    private String sknKekkaMnb = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    SystemAlarmTestRsltInfo() {
    }

    /**
     * <p>[概 要] 試験結果 Ｍ系（ＭＪ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果 Ｍ系（ＭＪ）
     */
    String getSknKekkaMjm() {
        return sknKekkaMjm;
    }

    /**
     * <p>[概 要] 試験結果 Ｍ系（ＭＪ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknKekkaMjm 試験結果 Ｍ系（ＭＪ）
     */
    void setSknKekkaMjm(String newSknKekkaMjm) {
        sknKekkaMjm = newSknKekkaMjm;
    }

    /**
     * <p>[概 要] 試験結果 Ｍ系（ＭＮ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果 Ｍ系（ＭＮ）
     */
    String getSknKekkaMnm() {
        return sknKekkaMnm;
    }

    /**
     * <p>[概 要] 試験結果 Ｍ系（ＭＮ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknKekkaMnm 試験結果 Ｍ系（ＭＮ）
     */
    void setSknKekkaMnm(String newSknKekkaMnm) {
        sknKekkaMnm = newSknKekkaMnm;
    }

    /**
     * <p>[概 要] 試験結果 Ｂ系（ＭＪ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果 Ｂ系（ＭＪ）
     */
    String getSknKekkaMjb() {
        return sknKekkaMjb;
    }

    /**
     * <p>[概 要] 試験結果 Ｂ系（ＭＪ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknKekkaMjb 試験結果 Ｂ系（ＭＪ）
     */
    void setSknKekkaMjb(String newSknKekkaMjb) {
        sknKekkaMjb = newSknKekkaMjb;
    }

    /**
     * <p>[概 要] 試験結果 Ｂ系（ＭＮ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果 Ｂ系（ＭＮ）
     */
    String getSknKekkaMnb() {
        return sknKekkaMnb;
    }

    /**
     * <p>[概 要] 試験結果 Ｂ系（ＭＮ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknKekkaMnb 試験結果 Ｂ系（ＭＮ）
     */
    void setSknKekkaMnb(String newSknKekkaMnb) {
        sknKekkaMnb = newSknKekkaMnb;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 試験結果 Ｍ系（ＭＪ）
        sb.append("sknKekkaMjm = ");
        sb.append(sknKekkaMjm);
        // 試験結果 Ｍ系（ＭＮ）
        sb.append(", sknKekkaMnm = ");
        sb.append(sknKekkaMnm);
        // 試験結果 Ｂ系（ＭＪ）
        sb.append(", sknKekkaMjb = ");
        sb.append(sknKekkaMjb);
        // 試験結果 Ｂ系（ＭＮ）
        sb.append(", sknKekkaMnb = ");
        sb.append(sknKekkaMnb);

        return sb.toString();
    }
}

/*
 * $Log: SystemAlarmTestRsltInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
