package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import jp.co.ntt_f.ops.client.common.transitioncontrol.ITransitionControlData;
import jp.co.ntt_f.ops.client.common.transitioncontrol.NotSupportedException;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;

/**
 * <p>[概 要] 対応情報登録・変更画面の共通引継ぎパラメータです。</p>
 * <p>[詳 細] 対応情報の登録画面や変更画面は2つの画面(1/2,2/2)で１つの機能を実現しています。
 * このクラスはその1/2と2/2の画面間のパラメータ引継ぎに使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/28 CWK2-0019 FC 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2006/06/28 相原 淳二 CWK2-0019 FC 対応
 */
// CWK2-0019 FC 修正開始
//public class SupportEntryCP {
public class SupportEntryCP  implements ITransitionControlData {
// CWK2-0019 FC 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportEntryCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面IDです。
     */
    private String gamenId;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 対応履歴IDです。
     */
    private long taiouRid = NullValueConstants.LONG_NULL;

    /**
     * 登録／変更データです。
     */
    private SupportEntryBO entryData = null;

    /**
     * 区分選択です。
     */
    private String divSel = null;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm = null;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;

    /**
     * サービスセンタです。
     */
    private String scNm = null;

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 対応装置名称です。
     */
    private String taiouSotNm = null;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2 = null;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportEntryCP() {
        super();
    }

    /**
     * <p>[概 要] 画面IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ID
     */
    public String getGamenId() {
        return gamenId;
    }

    /**
     * <p>[概 要] 画面IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ID
     */
    public void setGamenId(String newGamenId) {
        gamenId = newGamenId;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 対応基本IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }
    /**
     * <p>[概 要] 警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 対応履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ID
     */
    public long getTaiouRid() {
        return taiouRid;
    }

    /**
     * <p>[概 要] 対応履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouRid 対応履歴ID
     */
    public void setTaiouRid(long newTaiouRid) {
        taiouRid = newTaiouRid;
    }

    /**
     * <p>[概 要] 登録／変更データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録／変更データ
     */
    public SupportEntryBO getEntryData() {
        return entryData;
    }

    /**
     * <p>[概 要] 登録／変更データを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEntryData 登録／変更データ
     */
    public void setEntryData(SupportEntryBO newEntryData) {
        entryData = newEntryData;
    }

    /**
     * <p>[概 要] 区分選択を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 区分選択
     */
    public void setDivSel(String value) {
        divSel = value;
    }
    /**
     * <p>[概 要] 区分選択を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 区分選択
     */
    public String getDivSel() {
        return divSel;
    }

    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[概 要] サービスセンタを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] サービスセンタを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] ブロック支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        sitenNm = newSitenNm;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)
     */
    public String getSotNm2() {
        return sotNm2;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称(個別)
     */
    public void setSotNm2(String newSotNm2) {
        sotNm2 = newSotNm2;
    }

    /**
     * <p>[概 要] 対応装置名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置名称
     */
    public String getTaiouSotNm() {
        return taiouSotNm;
    }

    /**
     * <p>[概 要] 対応装置名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotNm 対応装置名称
     */
    public void setTaiouSotNm(String newTaiouSotNm) {
        taiouSotNm = newTaiouSotNm;
    }

    /**
     * <p>[概 要] 2重生成判定で使用する対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0019 FC 対応により追加。</p>
     * @return 対応基本ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getSupportBasicId() throws NotSupportedException {
        return getTaiouId();
    }

    /**
     * <p>[概 要] 2重生成判定で使用する警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0019 FC 対応により追加。</p>
     * @return 警報ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getAlarmId() throws NotSupportedException {
        throw new NotSupportedException();
    }

    /**
     * <p>[概 要] 2重生成判定で使用するビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0019 FC対応により追加。</p>
     * @return ビルID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public String getBilId() throws NotSupportedException {
        throw new NotSupportedException();
    }

    /**
     * <p>[概 要] 2重生成判定で使用する明細IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0019 FC 対応により追加。</p>
     * @return 明細ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getRowId() throws NotSupportedException {
        throw new NotSupportedException();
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
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", divSel = ");
        sb.append(divSel);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", taiouSotNm = ");
        sb.append(taiouSotNm);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", goki = ");
        sb.append(goki);
        // CWK2-0019 FC 追加開始
        sb.append(", supportBasicId = ");
        try {
            sb.append(getSupportBasicId());
        } catch (NotSupportedException e) {
            // 発生しません。
            e.printStackTrace();
        }
        sb.append(", alarmId = NotSupported");
        sb.append(", bilId = NotSupported");
        sb.append(", rowId = NotSupported");
        // CWK2-0019 FC 追加終了

        return sb.toString();

    }
}

/*
 * $Log: SupportEntryCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

