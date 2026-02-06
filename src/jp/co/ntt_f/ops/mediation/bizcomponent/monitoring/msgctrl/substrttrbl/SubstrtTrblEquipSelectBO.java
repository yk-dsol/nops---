package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.substrttrbl;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置情報検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/08 v3_2-35 変更</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2008/01/08 李 哲換 v3_2-35 変更
 */
final class SubstrtTrblEquipSelectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SubstrtTrblEquipSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです
     */
    public static final String MESSAGE_KEY = "SubstrtTrblEquipSelectBO";

    /**
     * 電文種別です。
     */
    private MsgKind msgKind = MsgKind.NULL;

    /**
     * 発生復旧フラグです。
     */
    private HeHuFlg heHuFlg = HeHuFlg.NULL;

    /**
     * 処理結果です。
     */
    private ProcResult procResult = ProcResult.NULL;

    /**
     * エラーコードです。
     */
    private ErrCd errCd = ErrCd.NULL;

    /**
     * 警報日時識別です。
     */
    private KeihodtSbt keihodtSbt = KeihodtSbt.NULL;

    /**
     * センタ接続装置履歴ＩＤです。
     */
    private long centerDivRid;

    /**
     * センタ接続装置ＩＤです。
     */
    private CenterDivId centerDivId = CenterDivId.NULL;

    /**
     * 設置フロアＣＤです。
     */
    private short floorCd;

    /**
     * 対応分類ＣＤです。
     */
    private short taioubunruiCd;

    /**
     * 資産管理会社ＣＤです。
     */
    private short sisnkaiCd;

    /**
     * 資産管理事業本部ＣＤです。
     */
    private short sisnjghbCd;

    /**
     * 資産管理事業部ＣＤです。
     */
    private short sisnjgbuCd;

    /**
     * 資産管理事業所ＣＤです。
     */
    private int sisnjgshCd;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm;

    /**
     * 資産管理会社履歴ＩＤです。
     */
    private long sisnkaiRid;

    /**
     * 資産管理事業所履歴ＩＤです。
     */
    private long sisnjgshRid;

    /**
     * ビル履歴ＩＤです。
     */
    private long billRid;

    /**
     * ビルＩＤです。
     */
    private String billId;

    //v3_2-35 追加開始
    /**
     * 資産管理会社CD(ビル)です。
     */
    private short sisnkaiBillCd = NullValueConstants.SHORT_NULL;
     //v3_2-35 追加終了

    /**
     * ブロック支店ＣＤです。
     */
    private short sitenCd;

    /**
     * 県域支店ＣＤです。
     */
    private short eigyoCd;

    /**
     * サービスセンタＣＤです。
     */
    private short scCd;

    /**
     * ビルランクＣＤです。
     */
    private byte blrankCd;

    /**
     * ブロック支店履歴ＩＤです。
     */
    private long sitenRid;

    /**
     * 県域支店履歴ＩＤです。
     */
    private long eigyoRid;

    /**
     * サービスセンタ履歴ＩＤです。
     */
    private long scRid;

    /**
     * 資産管理会社履歴ＩＤ(ビル)です。
     */
    private long sisnkaiBkRid;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 監視装置履歴ＩＤです。
     */
    private long ksouchiRid;

    /**
     * <p>[概 要] 電文種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文種別
     */
    public MsgKind getMsgKind() {
        return msgKind;
    }

    /**
     * <p>[概 要] 発生復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生復旧フラグ
     */
    public HeHuFlg getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public ProcResult getProcResult() {
        return procResult;
    }

    /**
     * <p>[概 要] エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーコード
     */
    public ErrCd getErrCd() {
        return errCd;
    }

    /**
     * <p>[概 要] 警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別
     */
    public KeihodtSbt getKeihodtSbt() {
        return keihodtSbt;
    }

    /**
     * センタ接続装置履歴ＩＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置履歴ＩＤ
     */
    public long getCenterDivRid() {
        return centerDivRid;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ
     */
    public CenterDivId getCenterDivId() {
        return centerDivId;
    }

    /**
     * 設置フロアＣＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public short getFloorCd() {
        return floorCd;
    }

    /**
     * 対応分類ＣＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ＣＤ
     */
    public short getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * 資産管理会社ＣＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public short getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * 資産管理事業本部ＣＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業本部ＣＤ
     */
    public short getSisnjghbCd() {
        return sisnjghbCd;
    }

    /**
     * 資産管理事業部ＣＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業部ＣＤ
     */
    public short getSisnjgbuCd() {
        return sisnjgbuCd;
    }

    /**
     * 資産管理事業所ＣＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * 設置フロア名称を返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * 対応分類名称を返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * 資産管理会社履歴ＩＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ
     */
    public long getSisnkaiRid() {
        return sisnkaiRid;
    }

    /**
     * 資産管理事業所履歴ＩＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所履歴ＩＤ
     */
    public long getSisnjgshRid() {
        return sisnjgshRid;
    }

    /**
     * ビル履歴ＩＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ＩＤ
     */
    public long getBillRid() {
        return billRid;
    }

    /**
     * ビルＩＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] 資産管理会社CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/08　v3_2-35 追加</p>
     * @return 資産管理会社CD(ビル)
    */
    public short getSisnkaiBillCd() {
          return sisnkaiBillCd;
    }

    /**
     * ブロック支店ＣＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public short getSitenCd() {
        return sitenCd;
    }

    /**
     * 県域支店ＣＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public short getEigyoCd() {
        return eigyoCd;
    }

    /**
     * サービスセンタＣＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public short getScCd() {
        return scCd;
    }

    /**
     * ビルランクＣＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public byte getBlrankCd() {
        return blrankCd;
    }

    /**
     * ブロック支店履歴ＩＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ＩＤ
     */
    public long getSitenRid() {
        return sitenRid;
    }

    /**
     * 県域支店履歴ＩＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴ＩＤ
     */
    public long getEigyoRid() {
        return eigyoRid;
    }

    /**
     * サービスセンタ履歴ＩＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ＩＤ
     */
    public long getScRid() {
        return scRid;
    }

    /**
     * 資産管理会社履歴ＩＤ(ビル)を返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ(ビル)
     */
    public long getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * 監視装置ＩＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * 監視装置履歴ＩＤを返します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ＩＤ
     */
    public long getKsouchiRid() {
        return ksouchiRid;
    }

    /**
     * <p>[概 要] 電文種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMsgKind 電文種別
     */
    public void setMsgKind(MsgKind newMsgKind) {
        this.msgKind = newMsgKind;
    }

    /**
     * <p>[概 要] 発生復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生復旧フラグ
     */
    public void setHeHuFlg(HeHuFlg newHeHuFlg) {
        this.heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcResult 処理結果
     */
    public void setProcResult(ProcResult newProcResult) {
        this.procResult = newProcResult;
    }

    /**
     * <p>[概 要] エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrCd エラーコード
     */
    public void setErrCd(ErrCd newErrCd) {
        this.errCd = newErrCd;
    }

    /**
     * <p>[概 要] 警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(KeihodtSbt newKeihodtSbt) {
        this.keihodtSbt = newKeihodtSbt;
    }

    /**
     * センタ接続装置履歴ＩＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivRid センタ接続装置履歴ＩＤ
     */
    public void setCenterDivRid(long newCenterDivRid) {
        this.centerDivRid = newCenterDivRid;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
     */
    public void setCenterDivId(CenterDivId newCenterDivId) {
        this.centerDivId = newCenterDivId;
    }

    /**
     * 設置フロアＣＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(short newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * 対応分類ＣＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類ＣＤ
     */
    public void setTaioubunruiCd(short newTaioubunruiCd) {
        this.taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * 資産管理会社ＣＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社ＣＤ
     */
    public void setSisnkaiCd(short newSisnkaiCd) {
        this.sisnkaiCd = newSisnkaiCd;
    }

    /**
     * 資産管理事業本部ＣＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjghbCd 資産管理事業本部ＣＤ
     */
    public void setSisnjghbCd(short newSisnjghbCd) {
        this.sisnjghbCd = newSisnjghbCd;
    }

    /**
     * 資産管理事業部ＣＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgbuCd 資産管理事業部ＣＤ
     */
    public void setSisnjgbuCd(short newSisnjgbuCd) {
        this.sisnjgbuCd = newSisnjgbuCd;
    }

    /**
     * 資産管理事業所ＣＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
    }

    /**
     * 設置フロア名称を設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        this.floorNm = newFloorNm;
    }

    /**
     * 対応分類名称を設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        this.taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * 資産管理会社履歴ＩＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiRid 資産管理会社履歴ＩＤ
     */
    public void setSisnkaiRid(long newSisnkaiRid) {
        this.sisnkaiRid = newSisnkaiRid;
    }

    /**
     * 資産管理事業所履歴ＩＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshRid 資産管理事業所履歴ＩＤ
     */
    public void setSisnjgshRid(long newSisnjgshRid) {
        this.sisnjgshRid = newSisnjgshRid;
    }

    /**
     * ビル履歴ＩＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ＩＤ
     */
    public void setBillRid(long newBillRid) {
        this.billRid = newBillRid;
    }

    /**
     * ビルＩＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] 資産管理会社CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/08　v3_2-35 追加</p>
     * @param newSisnkaiBillCd 資産管理会社CD(ビル)
     */
    public void setSisnkaiBillCd(short newSisnkaiBillCd) {
          this.sisnkaiBillCd = newSisnkaiBillCd;
    }

    /**
     * ブロック支店ＣＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(short newSitenCd) {
        this.sitenCd = newSitenCd;
    }

    /**
     * 県域支店ＣＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(short newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * サービスセンタＣＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(short newScCd) {
        this.scCd = newScCd;
    }

    /**
     * ビルランクＣＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクＣＤ
     */
    public void setBlrankCd(byte newBlrankCd) {
        this.blrankCd = newBlrankCd;
    }

    /**
     * ブロック支店履歴ＩＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ＩＤ
     */
    public void setSitenRid(long newSitenRid) {
        this.sitenRid = newSitenRid;
    }

    /**
     * 県域支店履歴ＩＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ＩＤ
     */
    public void setEigyoRid(long newEigyoRid) {
        this.eigyoRid = newEigyoRid;
    }

    /**
     * サービスセンタ履歴ＩＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ＩＤ
     */
    public void setScRid(long newScRid) {
        this.scRid = newScRid;
    }

    /**
     * 資産管理会社履歴ＩＤ(ビル)を設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkRid 資産管理会社履歴ＩＤ(ビル)
     */
    public void setSisnkaiBkRid(long newSisnkaiBkRid) {
        this.sisnkaiBkRid = newSisnkaiBkRid;
    }

    /**
     * 監視装置ＩＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * 監視装置履歴ＩＤを設定します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ＩＤ
     */
    public void setKsouchiRid(long newKsouchiRid) {
        this.ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("CenterDivRid = ");
        sb.append(centerDivRid);

        sb.append(", CenterDivId = ");
        sb.append(centerDivId);

        sb.append(", FloorCd = ");
        sb.append(floorCd);

        sb.append(", TaioubunruiCd = ");
        sb.append(taioubunruiCd);

        sb.append(", SisnkaiCd = ");
        sb.append(sisnkaiCd);

        sb.append(", SisnjghbCd = ");
        sb.append(sisnjghbCd);

        sb.append(", SisnjgbuCd = ");
        sb.append(sisnjgbuCd);

        sb.append(", SisnjgshCd = ");
        sb.append(sisnjgshCd);

        sb.append(", FloorNm = ");
        sb.append(floorNm);

        sb.append(", TaioubunruiNm = ");
        sb.append(taioubunruiNm);

        sb.append(", SisnkaiRid = ");
        sb.append(sisnkaiRid);

        sb.append(", SisnjgshRid = ");
        sb.append(sisnjgshRid);

        sb.append(", BillRid = ");
        sb.append(billRid);

        sb.append(", BillId = ");
        sb.append(billId);
        //v3_2-35 追加開始
        sb.append(", SisnkaiBillCd = ");
        sb.append(sisnkaiBillCd);
        //v3_2-35 追加終了
        sb.append(", SitenCd = ");
        sb.append(sitenCd);

        sb.append(", EigyoCd = ");
        sb.append(eigyoCd);

        sb.append(", ScCd = ");
        sb.append(scCd);

        sb.append(", BlrankCd = ");
        sb.append(blrankCd);

        sb.append(", SitenRid = ");
        sb.append(sitenRid);

        sb.append(", EigyoRid = ");
        sb.append(eigyoRid);

        sb.append(", ScRid = ");
        sb.append(scRid);

        sb.append(", SisnkaiBkRid = ");
        sb.append(sisnkaiBkRid);

        return sb.toString();
    }
}

/*
 * $Log: SubstrtTrblEquipSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
