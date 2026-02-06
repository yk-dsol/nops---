package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;


/**
 * <p>[概 要] 発生・復旧フラグ情報を保有します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public final class CommonMemoryInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonMemoryInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このオブジェクトをコンテキストやマップに格納する際のキーです。
     */
    public static final String BINDING_KEY = "COMMONMEMORY_INFO";

    /**
     * 発生・復旧フラグです。
     */
    private int hefuFlg;

    /**
     * 監視上限発生・復旧フラグです。
     */
    private int knUphefuFlg;

    /**
     * 監視下限発生・復旧フラグです。
     */
    private int knDnhefuFlg;

    /**
     * 保全上限発生・復旧フラグです。
     */
    private int hzUphefuFlg;

    /**
     * 保全下限発生・復旧フラグです。
     */
    private int hzDnhefuFlg;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommonMemoryInfo() {
    }

    /**
     * <p>[概 要] 発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ
     */
    public int getHefuFlg() {
        return hefuFlg;
    }


    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newHefuFlg 発生・復旧フラグ
     */
    void setHefuFlg(int newHefuFlg) {
        hefuFlg = newHefuFlg;
    }

    /**
     * <p>[概 要] 監視上限発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限発生・復旧フラグ
     */
    public int getKnUphefuFlg() {
        return knUphefuFlg;
    }


    /**
     * <p>[概 要] 監視上限発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newKnUphefuFlg 監視上限発生・復旧フラグ
     */
    void setKnUphefuFlg(int newKnUphefuFlg) {
        knUphefuFlg = newKnUphefuFlg;
    }

    /**
     * <p>[概 要] 監視下限発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限発生・復旧フラグ
     */
    public int getKnDnhefuFlg() {
        return knDnhefuFlg;
    }


    /**
     * <p>[概 要] 監視下限発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newKnDnhefuFlg 監視下限発生・復旧フラグ
     */
    void setKnDnhefuFlg(int newKnDnhefuFlg) {
        knDnhefuFlg = newKnDnhefuFlg;
    }

    /**
     * <p>[概 要] 保全上限発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限発生・復旧フラグ
     */
    public int getHzUphefuFlg() {
        return hzUphefuFlg;
    }


    /**
     * <p>[概 要] 保全上限発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newHzUphefuFlg 保全上限発生・復旧フラグ
     */
    void setHzUphefuFlg(int newHzUphefuFlg) {
        hzUphefuFlg = newHzUphefuFlg;
    }

    /**
     * <p>[概 要] 保全下限発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限発生・復旧フラグ
     */
    public int getHzDnhefuFlg() {
        return hzDnhefuFlg;
    }


    /**
     * <p>[概 要] 保全下限発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newHzDnhefuFlg 保全下限発生・復旧フラグ
     */
    void setHzDnhefuFlg(int newHzDnhefuFlg) {
        hzDnhefuFlg = newHzDnhefuFlg;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("commonMemoryInfo = [");
        sb.append("hefuFlg = ");
        sb.append(hefuFlg);
        sb.append(", knUphefuFlg = ");
        sb.append(knUphefuFlg);
        sb.append(", knDnhefuFlg = ");
        sb.append(knDnhefuFlg);
        sb.append(", hzUphefuFlg = ");
        sb.append(hzUphefuFlg);
        sb.append(", hzDnhefuFlg = ");
        sb.append(hzDnhefuFlg);
        sb.append("]");

        return new String(sb);

    }

}

/*
 * $Log: CommonMemoryInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
