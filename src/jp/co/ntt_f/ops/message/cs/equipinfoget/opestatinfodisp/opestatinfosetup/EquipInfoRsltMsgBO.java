package jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfosetup;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;


/**
 * <p>[概 要] 設備情報結果電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class EquipInfoRsltMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipInfoRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd = 0;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm = null;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = 0;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = 0;

    /**
     * サービスセンタ名称です。
     */
    private String scNm = null;

    /**
     * 資産管理会社ＣＤです。
     */
    private int sisnkaiCd = 0;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiNm = null;

    /**
     * ビルＩＤです。
     */
    private String billId = null;

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * ビル読み仮名です。
     */
    private String billKNm = null;

    /**
     * ビルランクです。
     */
    private int billRankCd = 0;

    /**
     * ビルランク記号です。
     */
    private String billRankNm = null;

    /**
     * 装置件数です。
     */
    private int equipCnt = 0;

    /**
     * 装置情報です。
     */
    private List[] equipInfo = null;

    /**
     * 運転状態情報項目件数です。
     */
    private int opeStatCnt = 0;

    /**
     * 運転状態情報項目情報です。
     */
    private List[] opeStatInfo = null;

    /**
     * 設備群リスト件数です。
     */
    private int equipListCnt = 0;

    /**
     * 設備群リスト情報です。
     */
    private List[] equipListInfo = null;

    /**
     * 設置フロアリスト件数です。
     */
    private int floorListCnt = 0;

    /**
     * 設置フロアリスト情報です。
     */
    private List[] floorListInfo = null;

    /**
     * 資産管理会社リスト件数です。
     */
    private int sisnkaiListCnt = 0;

    /**
     * 資産管理会社リスト情報です。
     */
    private List[] sisnkaiListInfo = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipInfoRsltMsgBO() {

        super();
    }


    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public EquipInfoRsltMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }


    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {

        this.sitenCd = newSitenCd;
    }


    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {

        this.sitenNm = newSitenNm;
    }


    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {

        this.eigyoCd = newEigyoCd;
    }


    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] なし。</p>
     * <p>[備 考] なし。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {

        this.eigyoNm = newEigyoNm;
    }


    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {

        this.scCd = newScCd;
    }


    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {

        this.scNm = newScNm;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社ＣＤ
     */
    public void setSisnkaiCd(int newSisnkaiCd) {

        this.sisnkaiCd = newSisnkaiCd;
    }


    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {

        this.sisnkaiNm = newSisnkaiNm;
    }


    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {

        this.billId = newBillId;
    }


    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {

        this.billNm = newBillNm;
    }


    /**
     * <p>[概 要] ビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKNm ビル読み仮名
     */
    public void setBillKNm(String newBillKNm) {

        this.billKNm = newBillKNm;
    }


    /**
     * <p>[概 要] ビルランクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRankCd ビルランク
     */
    public void setBillRankCd(int newBillRankCd) {

        this.billRankCd = newBillRankCd;
    }


    /**
     * <p>[概 要] ビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRankNm ビルランク記号
     */
    public void setBillRankNm(String newBillRankNm) {

        this.billRankNm = newBillRankNm;
    }


    /**
     * <p>[概 要] 装置件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipCnt 装置件数
     */
    public void setEquipCnt(int newEquipCnt) {

        this.equipCnt = newEquipCnt;
    }


    /**
     * <p>[概 要] 装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipInfo 装置情報
     */
    public void setEquipInfo(List[] newEquipInfo) {

        this.equipInfo = newEquipInfo;
    }


    /**
     * <p>[概 要] 運転状態情報項目件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatCnt 運転状態情報項目件数
     */
    public void setOpeStatCnt(int newOpeStatCnt) {

        this.opeStatCnt = newOpeStatCnt;
    }


    /**
     * <p>[概 要] 運転状態情報項目情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfo 運転状態情報項目情報
     */
    public void setOpeStatInfo(List[] newOpeStatInfo) {

        this.opeStatInfo = newOpeStatInfo;
    }


    /**
     * <p>[概 要] 設備群リスト件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipListCnt 設備群リスト件数
     */
    public void setEquipListCnt(int newEquipListCnt) {

        this.equipListCnt = newEquipListCnt;
    }


    /**
     * <p>[概 要] 設備群リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipListInfo 設備群リスト情報
     */
    public void setEquipListInfo(List[] newEquipListInfo) {

        this.equipListInfo = newEquipListInfo;
    }


    /**
     * <p>[概 要] 設置フロアリスト件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorListCnt 設置フロアリスト件数
     */
    public void setFloorListCnt(int newFloorListCnt) {

        this.floorListCnt = newFloorListCnt;
    }


    /**
     * <p>[概 要] 設置フロアリスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorListInfo 設置フロアリスト情報
     */
    public void setFloorListInfo(List[] newFloorListInfo) {

        this.floorListInfo = newFloorListInfo;
    }


    /**
     * <p>[概 要] 資産管理会社リスト件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiListCnt 資産管理会社リスト件数
     */
    public void setSisnkaiListCnt(int newSisnkaiListCnt) {

        this.sisnkaiListCnt = newSisnkaiListCnt;
    }


    /**
     * <p>[概 要] 資産管理会社リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiListInfo 資産管理会社リスト情報
     */
    public void setSisnkaiListInfo(List[] newSisnkaiListInfo) {

        this.sisnkaiListInfo = newSisnkaiListInfo;
    }


    /**
     * <p>[概 要] ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getSitenCd() {

        return sitenCd;
    }


    /**
     * <p>[概 要] ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {

        return sitenNm;
    }


    /**
     * <p>[概 要] 県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {

        return eigyoCd;
    }


    /**
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {

        return eigyoNm;
    }


    /**
     * <p>[概 要] サービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCd() {

        return scCd;
    }


    /**
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {

        return scNm;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public int getSisnkaiCd() {

        return sisnkaiCd;
    }


    /**
     * <p>[概 要] 資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称
     */
    public String getSisnkaiNm() {

        return sisnkaiNm;
    }


    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {

        return billNm;
    }


    /**
     * <p>[概 要] ビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    public String getBillKNm() {

        return billKNm;
    }


    /**
     * <p>[概 要] ビルランクを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク
     */
    public int getBillRankCd() {

        return billRankCd;
    }


    /**
     * <p>[概 要] ビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    public String getBillRankNm() {

        return billRankNm;
    }


    /**
     * <p>[概 要] 装置件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置件数
     */
    public int getEquipCnt() {

        return equipCnt;
    }


    /**
     * <p>[概 要] 装置情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置情報
     */
    public List[] getEquipInfo() {

        return equipInfo;
    }


    /**
     * <p>[概 要] 運転状態情報項目件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報項目件数
     */
    public int getOpeStatCnt() {

        return opeStatCnt;
    }


    /**
     * <p>[概 要] 運転状態情報項目情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報項目情報
     */
    public List[] getOpeStatInfo() {

        return opeStatInfo;
    }


    /**
     * <p>[概 要] 設備群リスト件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群リスト件数
     */
    public int getEquipListCnt() {

        return equipListCnt;
    }


    /**
     * <p>[概 要] 設備群リスト情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群リスト情報
     */
    public List[] getEquipListInfo() {

        return equipListInfo;
    }


    /**
     * <p>[概 要] 設置フロアリスト件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアリスト件数
     */
    public int getFloorListCnt() {

        return floorListCnt;
    }


    /**
     * <p>[概 要] 設置フロアリスト情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアリスト情報
     */
    public List[] getFloorListInfo() {

        return floorListInfo;
    }


    /**
     * <p>[概 要] 資産管理会社リスト件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社リスト件数
     */
    public int getSisnkaiListCnt() {

        return sisnkaiListCnt;
    }


    /**
     * <p>[概 要] 資産管理会社リスト情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社リスト情報
     */
    public List[] getSisnkaiListInfo() {

        return sisnkaiListInfo;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnkaiNm = ");
        sb.append(sisnkaiNm);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", billKNm = ");
        sb.append(billKNm);
        sb.append(", billRankCd = ");
        sb.append(billRankCd);
        sb.append(", billRankNm = ");
        sb.append(billRankNm);
        sb.append(", equipCnt = ");
        sb.append(equipCnt);
        if (equipInfo != null) {
            for (int i = 0; i < equipInfo.length; i++) {
                for (int j = 0; j < equipInfo[i].size(); j++) {
                    sb.append(", equipInfo[" + i + "] = ");
                    sb.append(equipInfo[i].get(j));
                }
            }
        } else {
            sb.append(", equipInfo =" + equipInfo);
        }
        sb.append(", opeStatCnt = ");
        sb.append(opeStatCnt);
        if (opeStatInfo != null) {
            for (int i = 0; i < opeStatInfo.length; i++) {
                for (int j = 0; j < opeStatInfo[i].size(); j++) {
                    sb.append(", opeStatInfo[" + i + "] = ");
                    sb.append(opeStatInfo[i].get(j));
                }
            }
        } else {
            sb.append(", opeStatInfo =" + opeStatInfo);
        }
        sb.append(", equipListCnt = ");
        sb.append(equipListCnt);
        if (equipListInfo != null) {
            for (int i = 0; i < equipListInfo.length; i++) {
                for (int j = 0; j < equipListInfo[i].size(); j++) {
                    sb.append(", equipListInfo[" + i + "] = ");
                    sb.append(equipListInfo[i].get(j));
                }
            }
        } else {
            sb.append(", equipListInfo =" + equipListInfo);
        }
        sb.append(", floorListCnt = ");
        sb.append(floorListCnt);
        if (floorListInfo != null) {
            for (int i = 0; i < floorListInfo.length; i++) {
                for (int j = 0; j < floorListInfo[i].size(); j++) {
                    sb.append(", floorListInfo[" + i + "] = ");
                    sb.append(floorListInfo[i].get(j));
                }
            }
        } else {
            sb.append(", floorListInfo =" + floorListInfo);
        }
        sb.append(", sisnkaiListCnt = ");
        sb.append(sisnkaiListCnt);
        if (sisnkaiListInfo != null) {
            for (int i = 0; i < sisnkaiListInfo.length; i++) {
                for (int j = 0; j < sisnkaiListInfo[i].size(); j++) {
                    sb.append(", sisnkaiListInfo[" + i + "] = ");
                    sb.append(sisnkaiListInfo[i].get(j));
                }
            }
        } else {
            sb.append(", sisnkaiListInfo =" + sisnkaiListInfo);
        }

        return sb.toString();
    }
}

/*
 * $Log: EquipInfoRsltMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */