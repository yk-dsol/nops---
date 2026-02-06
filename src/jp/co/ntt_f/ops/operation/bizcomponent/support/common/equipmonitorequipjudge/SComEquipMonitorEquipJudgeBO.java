package jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge;

import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備監視側装置判定処理のパラメータクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class SComEquipMonitorEquipJudgeBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComEquipMonitorEquipJudgeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "SCOMEQUIPMONITOREQUIPJUDGE_PARAM_KEY";

    /**
     * 監視装置IDのリストです。
     */
    private List sotiIdList;

    /**
     * 対応装置種別CDのリストです。
     */
    private List taiouSotisbtCdList;

    /**
     * 設備IDのリストです。
     */
    private List setubiIdList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComEquipMonitorEquipJudgeBO() {
        super();
    }

    /**
     * <p>[概 要] 設備IDのリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備IDのリスト
     */
    public List getSetubiIdList() {
        return setubiIdList;
    }

    /**
     * <p>[概 要] 設備IDのリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiIdList 設備IDのリスト
     */
    public void setSetubiIdList(List newSetubiIdList) {
        setubiIdList = newSetubiIdList;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public List getSotiIdList() {
        return sotiIdList;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdList 監視装置ID
     */
    public void setSotiIdList(List newSotiIdList) {
        sotiIdList = newSotiIdList;
    }

    /**
     * <p>[概 要] 対応装置種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置種別CD
     */
    public List getTaiouSotisbtCdList() {
        return taiouSotisbtCdList;
    }

    /**
     * <p>[概 要] 対応装置種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotisbtCdList 対応装置種別CD
     */
    public void setTaiouSotisbtCdList(List newTaiouSotisbtCdList) {
        taiouSotisbtCdList = newTaiouSotisbtCdList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("sotiIdList = ");
        sb.append(sotiIdList);
        sb.append(", taiouSotisbtCdList = ");
        sb.append(taiouSotisbtCdList);
        sb.append(", setubiIdList = ");
        sb.append(setubiIdList);

        return sb.toString();
    }

}

/*
 * $Log: SComEquipMonitorEquipJudgeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
