package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報履歴更新情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/20 CWK2-0223 PT2 対応により追加。</p>
 * <p>[履 歴] 2007/06/14 故障管理ID:0000371 対応。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2007/06/14 原口 雅則 故障管理ID:0000371 対応
 */

final class CheckInfoCollectKeihorUpdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectKeihorUpdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 診断グループ識別です。
     */
    private String sindanG;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 警報発生日時です。
     */
    private String keihotime;

    // 故障管理ID:0000371 追加開始
    /**
     * DI発生日時です。
     */
    private String diHasseiMdt = null;
    // 故障管理ID:0000371 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoCollectKeihorUpdBO() {
        super();
    }

    /**
     * <p>[概 要] 警報発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihotime 警報発生日時
     */
    public String getKeihotime() {
        return keihotime;
    }

    /**
     * <p>[概 要] 警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihotime 警報発生日時
     */
    public void setKeihotime(String newKeihotime) {
        keihotime = newKeihotime;
    }

    /**
     * <p>[概 要] 診断グループ識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sindanG 診断グループ識別
     */
    public String getSindanG() {
        return sindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanG 診断グループ識別
     */
    public void setSindanG(String newSindanG) {
        sindanG = newSindanG;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sotiId 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] DI発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0000371 対応により追加</p>
     * @return diHasseiMdt DI発生日時
     */
    public String getDiHasseiMdt() {
        return diHasseiMdt;
    }

    /**
     * <p>[概 要] DI発生日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0000371 対応により追加</p>
     * @param newDiHasseiMdt DI発生日時
     */
    public void setDiHasseiMdt(String newDiHasseiMdt) {
        diHasseiMdt = newDiHasseiMdt;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("sindanG = ");
        sb.append(sindanG);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", keihotime = ");
        sb.append(keihotime);
        // 故障管理ID:0000371 追加開始
        sb.append(", diHasseiMdt = ");
        sb.append(diHasseiMdt);
        // 故障管理ID:0000371 追加終了
        return sb.toString();
    }
}

/*
 * $Log: CheckInfoCollectKeihorUpdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
