package jp.co.ntt_f.ops.client.support.eventhistory.common;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispAlarmCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispCP;
// CWK2-0127PT2 追加行
import jp.co.ntt_f.ops.common.constants.AutoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.RenHaisnSbtConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuDomConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorydisp.eventhistorydisp.SupportInfoEntryChgBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
// CWK2-0097MA 削除行
//import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴から対応履歴を登録する為の編集を行うクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/01 CWK2-0040SI4 バグ改修 対応。
 *            2006/06/07 CWK2-0127PT2 対応。
 *            2006/08/17 CWK2-0097MA  対応。
 *            2007/02/20 v2_2-33      変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * @author 千葉 哲也 初版
 * @author 2006/05/30 千葉 哲也 CWK2-0040SI4 バグ修正
 * @author 2006/06/07 山口 優 CWK2-0127PT2 連絡・情報配信、操作履歴対応
 * @author 2006/08/17 山口 優 CWK2-0097MA  操作履歴対応
 * @author 2007/02/20 松島 寿 v2_2-33      変更
 */
public class SupportHistoryAddEdit {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportHistoryAddEdit.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EventHistoryDispAlarmCL.class);

    /**
     * 改行文字です。
     */
    private static final String STR_RETURN = "\r\n";

    /**
     * ヘッダーの区切り文字です。
     */
    private static final String SEPARATOR_HEADER = ":";

    /**
     * 定数「－」です。
     */
    public static final String STR_NULL = "－";

    /**
     * 定数「？」です。
     */
    public static final String STR_NO_DATA = "？";

    /**
     * 運転モードＣＤの表示項目です。
     */
    private static final String[] UNTN_CD_STR = {"吸込み温度優先モード", "吹出し温度設定モード"};

    /**
     * 端末共通情報取得部分です。
     */
    ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportHistoryAddEdit() { }

    /**
     * <p>[概 要] 対応履歴登録のBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selectRowgroupList 選択された行番号のリスト
     * @param evnetHistoryDataList イベント履歴表示リスト
     * @param cp イベント履歴表示画面間パラメータ
     * @param chgBo 対応履歴共通BO
     * @return 対応履歴登録のBO
     */
    public SupportInfoEntryChgBO setSupportInfoEntryChgBO(
            ArrayList selectRowgroupList, ArrayList evnetHistoryDataList,
                EventHistoryDispCP cp, SupportInfoEntryChgBO chgBo) {

        // 選択されたインデックスを格納する
        int rowGroupIndex = 0;
        // イベント履歴表示用BO
        EventHistorySrchDataBO dataBo = null;
        // 選択されたBO格納用です。
        ArrayList entryBoList = new ArrayList();

        for (int i = 0; i < selectRowgroupList.size(); i++) {
            // 選択行を取得します。
            rowGroupIndex = ((Integer)selectRowgroupList.get(i)).intValue();
            // BOを取得します。
            dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupIndex);
            // 送信用のリストに格納します。
            entryBoList.add(getSComSupportBasicEntryBO(dataBo, cp));

            // v2_2-33 追加開始
            // 復旧情報を保持している場合 復旧情報も登録する。
            if (dataBo.getKeihoIdRecv() != NullValueConstants.LONG_NULL) {
                SComSupportBasicEntryBO recvEntryBo = getSComSupportBasicEntryBO(dataBo, cp);

                // 対応区分を設定
                recvEntryBo.setTaiouKbn(TaiouKbnConstants.ALARM_REST);
                // 警報ＩＤを設定
                recvEntryBo.setKeihoId(dataBo.getKeihoIdRecv());
                // 対応日付
                recvEntryBo.setTaiouMdt(dataBo.getHukuDt());
                // 発生日時
                recvEntryBo.setHatuDt(null);
                // 復旧日時
                recvEntryBo.setHukuDt(dataBo.getHukuDt());
                // 警報日時識別を設定
                recvEntryBo.setKeihodtSbt(dataBo.getKeihodtFuSbt());
                // ユニット数を設定
                recvEntryBo.setUnitSu(dataBo.getUnitSuRecv());
                // 発生・復旧フラグを設定
                recvEntryBo.setHeHuFlg(dataBo.getHeHuFlgRecv());
                // 新設中試験モードフラグを設定
                recvEntryBo.setSinsetuFlg(dataBo.getSinsetuFlgRecv());
                // 停電マスクフラグを設定
                recvEntryBo.setTidenmskFlg(dataBo.getTidenmskFlgRecv());
                // 停電マスク中フラグを設定
                recvEntryBo.setTidenmskcFlg(dataBo.getTidenmskcFlgRecv());
                // 警報マスクフラグを設定
                recvEntryBo.setKeihoMskFlg(dataBo.getKeihoMskFlgRecv());
                // 警報マスク中フラグを設定
                recvEntryBo.setKeihoMskcFlg(dataBo.getKeihoMskcFlgRecv());
                // Ｂ系マスク中フラグを設定
                recvEntryBo.setBkeiFlg(dataBo.getBkeiFlgRecv());
                // ＲＥ試験中フラグを設定
                recvEntryBo.setResikenFlg(dataBo.getResikenFlgRecv());
                // 装置試験中フラグを設定
                recvEntryBo.setSikenFlg(dataBo.getSikenFlgRecv());
                // 遠隔試験中フラグを設定
                recvEntryBo.setEnsikenFlg(dataBo.getEnsikenFlgRecv());
                // 通信異常マスク中フラグを設定
                recvEntryBo.setTushincFlg(dataBo.getTushincFlgRecv());
                // 放電マスク中フラグを設定
                recvEntryBo.setHoudenFlg(dataBo.getHoudenFlgRecv());
                // 診断グループ識別を設定
                recvEntryBo.setShindanG(dataBo.getShindanGRecv());
                // 警報計測値グループＩＤを設定
                recvEntryBo.setKeihoKeisokutiGrpId(dataBo.getKeisokuGidRecv());

                // 送信用のリストに格納します。
                entryBoList.add(recvEntryBo);
            }
            // v2_2-33 追加終了
        }
        // BOに設定します。
        chgBo.setSComSupportBasicEntryBOList(entryBoList);

        return chgBo;
    }

    /**
     * <p>[概 要] 対応履歴登録へのパラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 選択されたレコードのBO
     * @param cp 検索表示画面間パラメータオブジェクト
     * @return 対応基本TBL登録･更新,対応履歴登録・更新用BO
     */
    private SComSupportBasicEntryBO getSComSupportBasicEntryBO(
            EventHistorySrchDataBO dataBo, EventHistoryDispCP cp) {
        // 対応履歴登録のパラメータを設定します。
        SComSupportBasicEntryBO basicEntryBo = new SComSupportBasicEntryBO(cp.getEventSrchBO());

        // 共通の設定項目
        getCommonEdit(basicEntryBo, dataBo, cp);
        // イベント履歴大区分を判定
        switch (dataBo.getEventLCd()) {

            // 警報「1」の場合
            case EventHistorySrchDataBO.L_CD_KEIHO:
                // 試験情報の場合
                if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {
                    // 警報マスク履歴の編集
                    getKeihoMskrEdit(basicEntryBo, dataBo);
                } else {
                    // 警報履歴の編集
                    getKeihorEdit(basicEntryBo, dataBo);
                }
                break;
            // 対応「2」の場合
            case EventHistorySrchDataBO.L_CD_TAIOU:
                // 対応履歴の編集
                getTaiourEdit(basicEntryBo, dataBo);
                break;
            // 操作「5」の場合
            case EventHistorySrchDataBO.L_CD_SOUSA:
                // 警報確認の編集
                getKeihoConfirmEdit(basicEntryBo, dataBo);
                break;
            // 連絡・情報配信「3」の場合
            case EventHistorySrchDataBO.L_CD_RENRAKU:
                // 連絡・情報配信の編集
                getRenhaisnsEdit(basicEntryBo, dataBo);
                break;
            // 遠隔制御「4」の場合
            case EventHistorySrchDataBO.L_CD_ENKAKU:
                if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_IPPAN) {
                    // 一般遠隔制御の場合
                    getIpanRemcontlEdit(basicEntryBo, dataBo);
                } else {
                    // ＭＡＣＳ遠隔制御の場合
                    getMacsRemcontlEdit(basicEntryBo, dataBo);
                }
                break;
            default:
                break;
        }


        return basicEntryBo;
    }


    /**
     * <p>[概 要] 共通項目の編集を行うクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param basicEntryBo 編集用オブジェクト
     * @param dataBo 画面表示用オブジェクト
     * @param cp 検索表示画面間パラメータオブジェクト
     */
    private void getCommonEdit(
            SComSupportBasicEntryBO basicEntryBo, EventHistorySrchDataBO dataBo, EventHistoryDispCP cp) {

        // ユーザ(ブロックCD)
        basicEntryBo.setUserKbn(clientInfo.getUserKbnCd());
        // 対応情報要求種別CD
        basicEntryBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
        // 対応基本ID
        basicEntryBo.setTaiouId(cp.getTaiouId());
        // 対応装置種別CD
        basicEntryBo.setTaiouSotiSbtCd(dataBo.getTaiouSotiSbtCd());
        // 発行者ユーザ区分コード
        basicEntryBo.setHaUserKbnCd(clientInfo.getUserKbnCd());
        // 共通クラスの呼び出し元
        basicEntryBo.setCallOrigin(SComSupportBasicEntryBO.CALL_ORIGIN_EVENT);
        // 対応区分ＣＤ
        basicEntryBo.setTaiouKbn(getInsTaiouKbn(dataBo));
        // 対応日付
        basicEntryBo.setTaiouMdt(dataBo.getEventDt());
    }

    /**
     * <p>[概 要] 警報確認の編集を行うクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param basicEntryBo 編集用オブジェクト
     * @param dataBo 画面表示用オブジェクト
     */
    private void getKeihoConfirmEdit(SComSupportBasicEntryBO basicEntryBo, EventHistorySrchDataBO dataBo) {

        // ブロック支店CD
        basicEntryBo.setSitenCd(dataBo.getSitenCd());
        // 県域支店CD
        basicEntryBo.setEigyoCd(dataBo.getEigyoCd());
        // サービスセンタCD
        basicEntryBo.setScCd(dataBo.getScCd());
        // ビルID
        basicEntryBo.setBillId(dataBo.getBillId());
        // ビル名称
        basicEntryBo.setBillNm(cnvStringCodetoNull(
                dataBo.getBillId(), dataBo.getBillRid(), dataBo.getBillNm()));
        // 設置フロアCD
        basicEntryBo.setFloorCd(dataBo.getFloorCd());
        // 設置フロア名称
        basicEntryBo.setFloorNm(cnvStringCodetoNull(dataBo.getFloorCd(), dataBo.getFloorNm()));
        // 監視装置ID
        basicEntryBo.setSotiId(dataBo.getSotiId());
        // 監視装置名称(個別)
        basicEntryBo.setSotNm2(cnvStringCodetoNull(
                dataBo.getSotiId(), dataBo.getSotiRid(), dataBo.getSotNm2()));
        // 号器
        basicEntryBo.setGoki(dataBo.getGoki());
        // 資産管理会社CD（装置）
        basicEntryBo.setSisnkaiSoCd(dataBo.getSisnkaiSoCd());
        // 資産管理会社名称（装置）
        basicEntryBo.setSisnkaiTaNm(cnvStringCodetoNull(dataBo.getSisnkaiSoCd(), dataBo.getSisnkaiNmSet()));
        // 対応装置名称
        basicEntryBo.setTaiouSotNm(cnvStringCodetoNull(dataBo.getSotiId(), dataBo.getSotNm1()));
        // 警報種別CD
        basicEntryBo.setKeihousbtCd(dataBo.getKeihousbtCd());
        // 警報内容CD
        basicEntryBo.setKeihouCd(dataBo.getKeihouCd());
        // 警報内容名称
        // CWK2-0097MA 修正行
//        basicEntryBo.setKeihouNm(cnvStringCodetoNull(dataBo.getKeihouCd(), dataBo.getKeihouNm()));
        basicEntryBo.setKeihouNm(cnvStringNmtoNullHand(dataBo.getKeihouNm()));
        // 対応分類CD
        basicEntryBo.setTaioubunruiCd(dataBo.getTaioubunruiCd());

        // 資産管理事業所CD
        basicEntryBo.setSisnjgshCd(dataBo.getSisnjgshCd());
        // 資産管理事業所名称
        basicEntryBo.setSisnjgshNm(cnvStringCodetoNull(
                dataBo.getSisnjgshCd(), dataBo.getSisnjgshRid(), dataBo.getSisnjgshNm()));
        // 発生復旧フラグ｢0｣（復旧）の場合は、発生復旧日付を復旧日付に設定する。
        if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            // 復旧日時
            basicEntryBo.setHukuDt(dataBo.getEventDt());
        // 発生復旧フラグ｢1｣（発生）の場合は、発生復旧日付を発生日付に設定する。
        } else {
            // 発生日時
            basicEntryBo.setHatuDt(dataBo.getEventDt());
        }
        // 警報日時識別
        basicEntryBo.setKeihodtSbt(dataBo.getKeihodtSbt());
        // 警報種別名称
        // CWK2-0097MA 修正行
//        basicEntryBo.setKeihousbtNm(cnvStringCodetoNull(dataBo.getKeihousbtCd(), dataBo.getKeihousbtNm()));
        basicEntryBo.setKeihousbtNm(cnvStringNmtoNullHand(dataBo.getKeihousbtNm()));
        // ユニット数
        basicEntryBo.setUnitSu(dataBo.getUnitSu());
        // 発生・復旧フラグ
        basicEntryBo.setHeHuFlg(dataBo.getHeHuFlg());
        // 新設中試験モードフラグ
        basicEntryBo.setSinsetuFlg(dataBo.getSinsetuFlg());
        // 停電マスクフラグ
        basicEntryBo.setTidenmskFlg(dataBo.getTidenmskFlg());
        // 停電マスク中フラグ
        basicEntryBo.setTidenmskcFlg(dataBo.getTidenmskcFlg());
        // 警報マスクフラグ
        basicEntryBo.setKeihoMskFlg(dataBo.getKeihoMskFlg());
        // 警報マスク中フラグ
        basicEntryBo.setKeihoMskcFlg(dataBo.getKeihoMskcFlg());
        // B系マスク中フラグ
        basicEntryBo.setBkeiFlg(dataBo.getBkeiFlg());
        // RE試験中フラグ
        basicEntryBo.setResikenFlg(dataBo.getResikenFlg());
        // 装置試験中フラグ
        basicEntryBo.setSikenFlg(dataBo.getSikenFlg());
        // 遠隔試験中フラグ
        basicEntryBo.setEnsikenFlg(dataBo.getEnsikenFlg());
        // 通信異常マスク中フラグ
        basicEntryBo.setTushincFlg(dataBo.getTushincFlg());
        // 放電マスク中フラグ
        basicEntryBo.setHoudenFlg(dataBo.getHoudenFlg());
        // 診断グループ識別
        basicEntryBo.setShindanG(dataBo.getShindanG());
        // 警報計測値グループID
        basicEntryBo.setKeihoKeisokutiGrpId(dataBo.getKeisokuGid());
        // 警報識別ＣＤ
        basicEntryBo.setKeihoSibtCd(dataBo.getKeihoSibtCd());
        // 警報識別詳細ＣＤ
        basicEntryBo.setKeihoSistCd(dataBo.getKeihoSistCd());
        // 共有フラグ
        basicEntryBo.setKyoyuFlg(dataBo.getKyoyuFlg());
        // 自社名称
        basicEntryBo.setJisya(dataBo.getKaisyaNm());
        // 自部門名称
        basicEntryBo.setJiBmn(dataBo.getBusyoNm());
        // 対応者名称
        basicEntryBo.setTaiouNm(dataBo.getTantosyaNm());

        // ブロック支店履歴ID
        basicEntryBo.setSitenRid(dataBo.getSitenRid());
        // 県域支店履歴ID
        basicEntryBo.setEigyoRid(dataBo.getEigyoRid());
        // サービスセンタ履歴ID
        basicEntryBo.setScRid(dataBo.getScRid());
        // ビル履歴ID
        basicEntryBo.setBillRid(dataBo.getBillRid());
        // 監視装置履歴ID
        basicEntryBo.setKsouchiRid(dataBo.getSotiRid());
        // 資産管理会社履歴ID(ビル)
        basicEntryBo.setSisnkaiBkRid(dataBo.getSisnkaiBkRid());
        // 対応分類名称
        // CWK2-0097MA 修正行
//        basicEntryBo.setTaioubunruiNm(cnvStringCodetoNull(dataBo.getTaioubunruiCd(), dataBo.getTaioubunruiNm()));
        basicEntryBo.setTaioubunruiNm(cnvStringNmtoNullHand(dataBo.getTaioubunruiNm()));
        // 資産管理会社履歴ID(装置)
        basicEntryBo.setSisnkaiSoRid(dataBo.getSisnkaiSoRid());
        // 資産管理事業所履歴ID
        basicEntryBo.setSisnjgshRid(dataBo.getSisnjgshRid());
        // CWK2-0097MA 追加開始
        // 資産管理会社CD(ビル)
        basicEntryBo.setSisnkaiBiCd(dataBo.getSisnkaiBiCd());
        // CWK2-0097MA 追加終了
    }

    /**
     * <p>[概 要] 警報履歴の編集を行うクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param basicEntryBo 編集用オブジェクト
     * @param dataBo 画面表示用オブジェクト
     */
    private void getKeihorEdit(SComSupportBasicEntryBO basicEntryBo, EventHistorySrchDataBO dataBo) {

        // CWK2-0040 SI4 修正開始
        // 警報ＩＤ
        basicEntryBo.setKeihoId(dataBo.getKeihoId());
        // CWK2-0040 SI4 修正終了
        // ブロック支店CD
        basicEntryBo.setSitenCd(dataBo.getSitenCd());
        // 県域支店CD
        basicEntryBo.setEigyoCd(dataBo.getEigyoCd());
        // サービスセンタCD
        basicEntryBo.setScCd(dataBo.getScCd());
        // ビルID
        basicEntryBo.setBillId(dataBo.getBillId());
        // ビル名称
        basicEntryBo.setBillNm(cnvStringCodetoNull(
                dataBo.getBillId(), dataBo.getBillRid(), dataBo.getBillNm()));
        // 設置フロアCD
        basicEntryBo.setFloorCd(dataBo.getFloorCd());
        // 設置フロア名称
        basicEntryBo.setFloorNm(cnvStringCodetoNull(dataBo.getFloorCd(), dataBo.getFloorNm()));
        // 監視装置ID
        basicEntryBo.setSotiId(dataBo.getSotiId());
        // 監視装置名称(個別)
        basicEntryBo.setSotNm2(cnvStringCodetoNull(
                dataBo.getSotiId(), dataBo.getSotiRid(), dataBo.getSotNm2()));
        // 号器
        basicEntryBo.setGoki(dataBo.getGoki());
        // 資産管理会社CD（装置）
        basicEntryBo.setSisnkaiSoCd(dataBo.getSisnkaiSoCd());
        // 資産管理会社名称（装置）
        basicEntryBo.setSisnkaiTaNm(cnvStringCodetoNull(dataBo.getSisnkaiSoCd(), dataBo.getSisnkaiNmSet()));
        // 対応装置名称
        basicEntryBo.setTaiouSotNm(cnvStringCodetoNull(dataBo.getSotiId(), dataBo.getSotNm1()));
        // 警報種別CD
        basicEntryBo.setKeihousbtCd(dataBo.getKeihousbtCd());
        // 警報内容CD
        basicEntryBo.setKeihouCd(dataBo.getKeihouCd());
        // 警報内容名称
        basicEntryBo.setKeihouNm(cnvStringCodetoNull(dataBo.getKeihouCd(), dataBo.getKeihouNm()));
        // 対応分類CD
        basicEntryBo.setTaioubunruiCd(dataBo.getTaioubunruiCd());

        // 資産管理事業所CD
        basicEntryBo.setSisnjgshCd(dataBo.getSisnjgshCd());
        // 資産管理事業所名称
        basicEntryBo.setSisnjgshNm(cnvStringCodetoNull(
                dataBo.getSisnjgshCd(), dataBo.getSisnjgshRid(), dataBo.getSisnjgshNm()));
        // 発生復旧フラグ｢0｣（復旧）の場合は、発生復旧日付を復旧日付に設定する。
        if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            // 復旧日時
            basicEntryBo.setHukuDt(dataBo.getEventDt());
        // 発生復旧フラグ｢1｣（発生）の場合は、発生復旧日付を発生日付に設定する。
        } else {
            // 発生日時
            basicEntryBo.setHatuDt(dataBo.getEventDt());
        }
        // 警報日時識別
        basicEntryBo.setKeihodtSbt(dataBo.getKeihodtSbt());
        // 警報種別名称
        basicEntryBo.setKeihousbtNm(cnvStringCodetoNull(dataBo.getKeihousbtCd(), dataBo.getKeihousbtNm()));
        // ユニット数
        basicEntryBo.setUnitSu(dataBo.getUnitSu());
        // 発生・復旧フラグ
        basicEntryBo.setHeHuFlg(dataBo.getHeHuFlg());
        // 新設中試験モードフラグ
        basicEntryBo.setSinsetuFlg(dataBo.getSinsetuFlg());
        // 停電マスクフラグ
        basicEntryBo.setTidenmskFlg(dataBo.getTidenmskFlg());
        // 停電マスク中フラグ
        basicEntryBo.setTidenmskcFlg(dataBo.getTidenmskcFlg());
        // 警報マスクフラグ
        basicEntryBo.setKeihoMskFlg(dataBo.getKeihoMskFlg());
        // 警報マスク中フラグ
        basicEntryBo.setKeihoMskcFlg(dataBo.getKeihoMskcFlg());
        // B系マスク中フラグ
        basicEntryBo.setBkeiFlg(dataBo.getBkeiFlg());
        // RE試験中フラグ
        basicEntryBo.setResikenFlg(dataBo.getResikenFlg());
        // 装置試験中フラグ
        basicEntryBo.setSikenFlg(dataBo.getSikenFlg());
        // 遠隔試験中フラグ
        basicEntryBo.setEnsikenFlg(dataBo.getEnsikenFlg());
        // 通信異常マスク中フラグ
        basicEntryBo.setTushincFlg(dataBo.getTushincFlg());
        // 放電マスク中フラグ
        basicEntryBo.setHoudenFlg(dataBo.getHoudenFlg());
        // 診断グループ識別
        basicEntryBo.setShindanG(dataBo.getShindanG());
        // 警報計測値グループID
        basicEntryBo.setKeihoKeisokutiGrpId(dataBo.getKeisokuGid());
        // 警報識別ＣＤ
        basicEntryBo.setKeihoSibtCd(dataBo.getKeihoSibtCd());
        // 警報識別詳細ＣＤ
        basicEntryBo.setKeihoSistCd(dataBo.getKeihoSistCd());
        // 共有フラグ
        basicEntryBo.setKyoyuFlg(dataBo.getKyoyuFlg());
        // 自社名称
        basicEntryBo.setJisya(clientInfo.getCompanyNm());
        // 自部門名称
        basicEntryBo.setJiBmn(clientInfo.getBusyoNm());
        // 対応者名称
        basicEntryBo.setTaiouNm(getClientUserNm());

        // ブロック支店履歴ID
        basicEntryBo.setSitenRid(dataBo.getSitenRid());
        // 県域支店履歴ID
        basicEntryBo.setEigyoRid(dataBo.getEigyoRid());
        // サービスセンタ履歴ID
        basicEntryBo.setScRid(dataBo.getScRid());
        // ビル履歴ID
        basicEntryBo.setBillRid(dataBo.getBillRid());
        // 監視装置履歴ID
        basicEntryBo.setKsouchiRid(dataBo.getSotiRid());
        // 資産管理会社履歴ID(ビル)
        basicEntryBo.setSisnkaiBkRid(dataBo.getSisnkaiBkRid());
        // 対応分類名称
        basicEntryBo.setTaioubunruiNm(cnvStringCodetoNull(dataBo.getTaioubunruiCd(), dataBo.getTaioubunruiNm()));
        // 資産管理会社履歴ID(装置)
        basicEntryBo.setSisnkaiSoRid(dataBo.getSisnkaiSoRid());
        // 資産管理事業所履歴ID
        basicEntryBo.setSisnjgshRid(dataBo.getSisnjgshRid());
        // CWK2-0097MA 追加開始
        // 資産管理会社CD(ビル)
        basicEntryBo.setSisnkaiBiCd(dataBo.getSisnkaiBiCd());
        // CWK2-0097MA 追加終了
    }

    /**
     * <p>[概 要] 警報マスク履歴の編集を行うクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param basicEntryBo 編集用オブジェクト
     * @param dataBo 画面表示用オブジェクト
     */
    private void getKeihoMskrEdit(SComSupportBasicEntryBO basicEntryBo, EventHistorySrchDataBO dataBo) {

        // ブロック支店CD
        basicEntryBo.setSitenCd(dataBo.getSitenCd());
        // 県域支店CD
        basicEntryBo.setEigyoCd(dataBo.getEigyoCd());
        // サービスセンタCD
        basicEntryBo.setScCd(dataBo.getScCd());
        // ビルID
        basicEntryBo.setBillId(dataBo.getBillId());
        // ビル名称
        basicEntryBo.setBillNm(cnvStringCodetoNull(
                dataBo.getBillId(), dataBo.getBillRid(), dataBo.getBillNm()));
        // 設置フロアCD
        basicEntryBo.setFloorCd(dataBo.getFloorCd());
        // 設置フロア名称
        basicEntryBo.setFloorNm(cnvStringCodetoNull(dataBo.getFloorCd(), dataBo.getFloorNm()));
        // 監視装置ID
        basicEntryBo.setSotiId(dataBo.getSotiId());
        // 監視装置名称(個別)
        basicEntryBo.setSotNm2(cnvStringCodetoNull(
                dataBo.getSotiId(), dataBo.getSotiRid(), dataBo.getSotNm2()));
        // 号器
        basicEntryBo.setGoki(dataBo.getGoki());
        // 資産管理会社CD（装置）
        basicEntryBo.setSisnkaiSoCd(dataBo.getSisnkaiSoCd());
        // 資産管理会社名称（装置）
        basicEntryBo.setSisnkaiTaNm(cnvStringCodetoNull(dataBo.getSisnkaiSoCd(), dataBo.getSisnkaiNmSet()));
        // 対応装置名称
        basicEntryBo.setTaiouSotNm(cnvStringCodetoNull(dataBo.getSotiId(), dataBo.getSotNm1()));
        // 対応内容
        basicEntryBo.setTaiouNaiyo(getAlarmHistoryDTTaiouNaiyo(dataBo));

        // 自社名称
        basicEntryBo.setJisya(clientInfo.getCompanyNm());
        // 自部門名称
        basicEntryBo.setJiBmn(clientInfo.getBusyoNm());
        // 対応者名称
        basicEntryBo.setTaiouNm(getClientUserNm());

        // ブロック支店履歴ID
        basicEntryBo.setSitenRid(dataBo.getSitenRid());
        // 県域支店履歴ID
        basicEntryBo.setEigyoRid(dataBo.getEigyoRid());
        // サービスセンタ履歴ID
        basicEntryBo.setScRid(dataBo.getScRid());
        // ビル履歴ID
        basicEntryBo.setBillRid(dataBo.getBillRid());
        // 監視装置履歴ID
        basicEntryBo.setKsouchiRid(dataBo.getSotiRid());
        // 資産管理会社履歴ID(ビル)
        basicEntryBo.setSisnkaiBkRid(dataBo.getSisnkaiBkRid());
        // 対応分類名称
        basicEntryBo.setTaioubunruiNm(cnvStringCodetoNull(dataBo.getTaioubunruiCd(), dataBo.getTaioubunruiNm()));
        // 資産管理会社履歴ID(装置)
        basicEntryBo.setSisnkaiSoRid(dataBo.getSisnkaiSoRid());
        // 資産管理事業所履歴ID
        basicEntryBo.setSisnjgshRid(dataBo.getSisnjgshRid());
        // CWK2-0097MA 追加開始
        // 資産管理会社CD(ビル)
        basicEntryBo.setSisnkaiBiCd(dataBo.getSisnkaiBiCd());
        // CWK2-0097MA 追加終了
    }

    /**
     * <p>[概 要] 対応履歴の編集を行うクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param basicEntryBo 編集用オブジェクト
     * @param dataBo 画面表示用オブジェクト
     */
    private void getTaiourEdit(SComSupportBasicEntryBO basicEntryBo, EventHistorySrchDataBO dataBo) {

        // CWK2-0040 SI4 修正開始
        // 警報ＩＤ
        basicEntryBo.setKeihoId(dataBo.getKeihoId());
        // CWK2-0040 SI4 修正終了
        // 対応履歴ID（関連ファイル存在チェックに必要）
        basicEntryBo.setTaiouRId(dataBo.getTaiouRid());
        // ブロック支店CD
        basicEntryBo.setSitenCd(dataBo.getSitenCd());
        // 県域支店CD
        basicEntryBo.setEigyoCd(dataBo.getEigyoCd());
        // サービスセンタCD
        basicEntryBo.setScCd(dataBo.getScCd());
        // ビルID
        basicEntryBo.setBillId(dataBo.getBillId());
        // ビル名称
        basicEntryBo.setBillNm(cnvStringNmtoNullHand(dataBo.getBillNm()));
        // 設置フロアCD
        basicEntryBo.setFloorCd(dataBo.getFloorCd());
        // 設置フロア名称
        basicEntryBo.setFloorNm(cnvStringNmtoNullHand(dataBo.getFloorNm()));
        // 監視装置ID
        basicEntryBo.setSotiId(dataBo.getSotiId());
        // 監視装置名称(個別)
        basicEntryBo.setSotNm2(cnvStringNmtoNullHand(dataBo.getSotNm2()));
        // 号器
        basicEntryBo.setGoki(dataBo.getGoki());
        // 資産管理会社CD（装置）
        basicEntryBo.setSisnkaiSoCd(dataBo.getSisnkaiSoCd());
        // 資産管理会社名称（装置）
        basicEntryBo.setSisnkaiTaNm(cnvStringNmtoNullHand(dataBo.getSisnkaiNmSet()));
        // 対応装置名称
        basicEntryBo.setTaiouSotNm(cnvStringNmtoNullHand(dataBo.getTaiouSotNm()));
        // 警報種別CD
        basicEntryBo.setKeihousbtCd(dataBo.getKeihousbtCd());
        // 警報内容CD
        basicEntryBo.setKeihouCd(dataBo.getKeihouCd());
        // 警報内容名称
//        basicEntryBo.setKeihouNm(cnvStringCodetoNull(dataBo.getKeihouCd(), dataBo.getKeihouNm()));
        basicEntryBo.setKeihouNm(cnvStringNmtoNullHand(dataBo.getKeihouNm()));
        // 対応分類CD
        basicEntryBo.setTaioubunruiCd(dataBo.getTaioubunruiCd());

        // 資産管理事業所CD
        basicEntryBo.setSisnjgshCd(dataBo.getSisnjgshCd());
        // 資産管理事業所名称
//        basicEntryBo.setSisnjgshNm(cnvStringCodetoNull(
//                dataBo.getSisnjgshCd(), dataBo.getSisnjgshRid(), dataBo.getSisnjgshNm()));
        basicEntryBo.setSisnjgshNm(cnvStringNmtoNullHand(dataBo.getSisnjgshNm()));
        // 警報日時識別
        basicEntryBo.setKeihodtSbt(dataBo.getKeihodtSbt());
        // 警報種別名称
//        basicEntryBo.setKeihousbtNm(cnvStringCodetoNull(dataBo.getKeihousbtCd(), dataBo.getKeihousbtNm()));
        basicEntryBo.setKeihousbtNm(cnvStringNmtoNullHand(dataBo.getKeihousbtNm()));
        // ユニット数
        basicEntryBo.setUnitSu(dataBo.getUnitSu());
        // 発生・復旧フラグ
        basicEntryBo.setHeHuFlg(dataBo.getHeHuFlg());
        // 新設中試験モードフラグ
        basicEntryBo.setSinsetuFlg(dataBo.getSinsetuFlg());
        // 停電マスクフラグ
        basicEntryBo.setTidenmskFlg(dataBo.getTidenmskFlg());
        // 停電マスク中フラグ
        basicEntryBo.setTidenmskcFlg(dataBo.getTidenmskcFlg());
        // 警報マスクフラグ
        basicEntryBo.setKeihoMskFlg(dataBo.getKeihoMskFlg());
        // 警報マスク中フラグ
        basicEntryBo.setKeihoMskcFlg(dataBo.getKeihoMskcFlg());
        // B系マスク中フラグ
        basicEntryBo.setBkeiFlg(dataBo.getBkeiFlg());
        // RE試験中フラグ
        basicEntryBo.setResikenFlg(dataBo.getResikenFlg());
        // 装置試験中フラグ
        basicEntryBo.setSikenFlg(dataBo.getSikenFlg());
        // 遠隔試験中フラグ
        basicEntryBo.setEnsikenFlg(dataBo.getEnsikenFlg());
        // 通信異常マスク中フラグ
        basicEntryBo.setTushincFlg(dataBo.getTushincFlg());
        // 放電マスク中フラグ
        basicEntryBo.setHoudenFlg(dataBo.getHoudenFlg());
        // 診断グループ識別
        basicEntryBo.setShindanG(dataBo.getShindanG());
        // 警報計測値グループID
        basicEntryBo.setKeihoKeisokutiGrpId(dataBo.getKeisokuGid());
        // 警報識別ＣＤ
        basicEntryBo.setKeihoSibtCd(dataBo.getKeihoSibtCd());
        // 警報識別詳細ＣＤ
        basicEntryBo.setKeihoSistCd(dataBo.getKeihoSistCd());
        // 共有フラグ
        basicEntryBo.setKyoyuFlg(dataBo.getKyoyuFlg());
        // 対応内容
        basicEntryBo.setTaiouNaiyo(dataBo.getTaiouNaiyo());
        // 連絡手段CD
        basicEntryBo.setRenrakuSCd(dataBo.getRenrakuSCd());
        // 連絡方向
        basicEntryBo.setRenrakuDom(dataBo.getRenrakuDom());
        // 連絡結果。
        basicEntryBo.setRenrakuKeka(dataBo.getRenrakuKeka());
        // 相手先会社名称
        basicEntryBo.setAudiCompNm(dataBo.getAudiCompNm());
        // 相手先部門名称
        basicEntryBo.setAudiBumnNm(dataBo.getAudiBumnNm());
        // 相手先対応者名（混在）
        basicEntryBo.setAudiTaioTaNm(dataBo.getAudiTaioTaNm());
        // 相手先連絡番号
        basicEntryBo.setAudiTel(dataBo.getAudiTel());
        // 連絡・情報配信履歴ＩＤ
        basicEntryBo.setRenHaisnSId(dataBo.getRenHaisnSId());
        // ＮＧ要因
        basicEntryBo.setNgYouin(dataBo.getNgYouin());
        // 自社名称
        basicEntryBo.setJisya(dataBo.getJisya());
        // 自部門名称
        basicEntryBo.setJiBmn(dataBo.getJibmn());
        // 対応者名称
        basicEntryBo.setTaiouNm(dataBo.getTaiouNm());

        // ブロック支店履歴ID
        basicEntryBo.setSitenRid(dataBo.getSitenRid());
        // 県域支店履歴ID
        basicEntryBo.setEigyoRid(dataBo.getEigyoRid());
        // サービスセンタ履歴ID
        basicEntryBo.setScRid(dataBo.getScRid());
        // ビル履歴ID
        basicEntryBo.setBillRid(dataBo.getBillRid());
        // 監視装置履歴ID
        basicEntryBo.setKsouchiRid(dataBo.getSotiRid());
        // 資産管理会社履歴ID(ビル)
        basicEntryBo.setSisnkaiBkRid(dataBo.getSisnkaiBkRid());
        // 対応分類名称
//        basicEntryBo.setTaioubunruiNm(cnvStringCodetoNull(dataBo.getTaioubunruiCd(), dataBo.getTaioubunruiNm()));
        basicEntryBo.setTaioubunruiNm(cnvStringNmtoNullHand(dataBo.getTaioubunruiNm()));
        // 資産管理会社履歴ID(装置)
        basicEntryBo.setSisnkaiSoRid(dataBo.getSisnkaiSoRid());
        // 資産管理事業所履歴ID
        basicEntryBo.setSisnjgshRid(dataBo.getSisnjgshRid());
        // CWK2-0097MA 追加開始
        // 資産管理会社CD(ビル)
        basicEntryBo.setSisnkaiBiCd(dataBo.getSisnkaiBiCd());
        // CWK2-0097MA 追加終了

    }

    /**
     * <p>[概 要] 連絡・情報配信履歴の編集を行うクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param basicEntryBo 編集用オブジェクト
     * @param dataBo 画面表示用オブジェクト
     */
    private void getRenhaisnsEdit(SComSupportBasicEntryBO basicEntryBo, EventHistorySrchDataBO dataBo) {

        // CWK2-0040 SI4 修正開始
        // 警報ＩＤ
        basicEntryBo.setKeihoId(dataBo.getKeihoId());
        // CWK2-0040 SI4 修正終了
        // 対応内容
        basicEntryBo.setTaiouNaiyo(dataBo.getRenrakuNaiyo());
        // 連絡手段CD
        basicEntryBo.setRenrakuSCd(dataBo.getSoshinCd());
        // 連絡方向（固定値:1）
        basicEntryBo.setRenrakuDom(RenrakuDomConstants.LEFT);
        // 連絡結果。
        basicEntryBo.setRenrakuKeka(dataBo.getRenrakuKeka());
        // 相手先会社名称
        basicEntryBo.setAudiCompNm(dataBo.getRenrakuCompNm());
        // 相手先部門名称
        basicEntryBo.setAudiBumnNm(dataBo.getRenrakuBumnNm());
        // 相手先対応者名（混在）
        basicEntryBo.setAudiTaioTaNm(dataBo.getRenrakuAiteNm());
        // 相手先連絡番号
        basicEntryBo.setAudiTel(dataBo.getRenrakuTfm());
        // 連絡・情報配信履歴ＩＤ
        basicEntryBo.setRenHaisnSId(dataBo.getRenHaisnSId());
        // ＮＧ要因
        basicEntryBo.setNgYouin(dataBo.getNgYouin());
        // 自社名称
        basicEntryBo.setJisya(dataBo.getTaiouCompNm());
        // 自部門名称
        basicEntryBo.setJiBmn(dataBo.getTaiouBumnNm());
        // 対応者名称
        basicEntryBo.setTaiouNm(dataBo.getTaiouNm());

        // CWK2-0127PT2 追加開始
        // 自動/手動区分CDが自動「0」の場合
        if (dataBo.getAutoKbnCd() == AutoKbnCdConstants.AUTOMATIC) {
            // ブロック支店CD
            basicEntryBo.setSitenCd(dataBo.getSitenCd());
            // ブロック支店履歴ID
            basicEntryBo.setSitenRid(dataBo.getSitenRid());
            // 県域支店CD
            basicEntryBo.setEigyoCd(dataBo.getEigyoCd());
            // 県域支店履歴ID
            basicEntryBo.setEigyoRid(dataBo.getEigyoRid());
            // サービスセンタCD
            basicEntryBo.setScCd(dataBo.getScCd());
            // サービスセンタ履歴ID
            basicEntryBo.setScRid(dataBo.getScRid());

            // ビルID
            basicEntryBo.setBillId(dataBo.getBillId());
            // ビル履歴ID
            basicEntryBo.setBillRid(dataBo.getBillRid());
            // ビル名称
            basicEntryBo.setBillNm(cnvStringCodetoNull(
                    dataBo.getBillId(), dataBo.getBillRid(), dataBo.getBillNm()));
            // 設置フロアCD
            basicEntryBo.setFloorCd(dataBo.getFloorCd());
            // 設置フロア名称
            basicEntryBo.setFloorNm(cnvStringCodetoNull(dataBo.getFloorCd(), dataBo.getFloorNm()));

            // 対応装置種別CD
            basicEntryBo.setTaiouSotiSbtCd(dataBo.getTaiouSotiSbtCd());

            // 監視装置ID
            basicEntryBo.setSotiId(dataBo.getSotiId());
            // 監視装置履歴ID
            basicEntryBo.setKsouchiRid(dataBo.getSotiRid());
            // 対応装置名称
            basicEntryBo.setTaiouSotNm(cnvStringCodetoNull(dataBo.getSotiId(), dataBo.getSotNm1()));
            // 監視装置名称(個別)
            basicEntryBo.setSotNm2(cnvStringCodetoNull(
                    dataBo.getSotiId(), dataBo.getSotiRid(), dataBo.getSotNm2()));
            // 号器
            basicEntryBo.setGoki(dataBo.getGoki());
            // CWK2-0097MA 追加開始
            // 資産管理会社CD(ビル)
            basicEntryBo.setSisnkaiBiCd(dataBo.getSisnkaiBiCd());
            // CWK2-0097MA 追加終了
            // 資産管理会社履歴ID(ビル)
            basicEntryBo.setSisnkaiBkRid(dataBo.getSisnkaiBkRid());
            // 資産管理会社CD（装置）
            basicEntryBo.setSisnkaiSoCd(dataBo.getSisnkaiSoCd());
            // 資産管理会社履歴ID(装置)
            basicEntryBo.setSisnkaiSoRid(dataBo.getSisnkaiSoRid());
            // 資産管理会社名称（装置）
            basicEntryBo.setSisnkaiTaNm(cnvStringCodetoNull(dataBo.getSisnkaiSoCd(), dataBo.getSisnkaiNmSet()));
            // 資産管理事業所CD
            basicEntryBo.setSisnjgshCd(dataBo.getSisnjgshCd());
            // 資産管理事業所履歴ID
            basicEntryBo.setSisnjgshRid(dataBo.getSisnjgshRid());
            // 資産管理事業所名称
            basicEntryBo.setSisnjgshNm(cnvStringCodetoNull(
                    dataBo.getSisnjgshCd(), dataBo.getSisnjgshRid(), dataBo.getSisnjgshNm()));

            // ユニット数
            basicEntryBo.setUnitSu(dataBo.getUnitSu());
            // 発生・復旧フラグ
            basicEntryBo.setHeHuFlg(dataBo.getHeHuFlg());
            // 発生復旧フラグ｢0｣（復旧）の場合は、発生復旧日付を復旧日付に設定する。
            if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                // 復旧日時
                basicEntryBo.setHukuDt(dataBo.getEventDt());
            // 発生復旧フラグ｢1｣（発生）の場合は、発生復旧日付を発生日付に設定する。
            } else {
                // 発生日時
                basicEntryBo.setHatuDt(dataBo.getEventDt());
            }

            // 警報内容CD
            basicEntryBo.setKeihouCd(dataBo.getKeihouCd());
            // 警報内容名称
            basicEntryBo.setKeihouNm(cnvStringCodetoNull(dataBo.getKeihouCd(), dataBo.getKeihouNm()));
            // 警報種別CD
            basicEntryBo.setKeihousbtCd(dataBo.getKeihousbtCd());
            // 警報種別名称
            basicEntryBo.setKeihousbtNm(cnvStringCodetoNull(dataBo.getKeihousbtCd(), dataBo.getKeihousbtNm()));
            // 警報日時識別
            basicEntryBo.setKeihodtSbt(dataBo.getKeihodtSbt());
            // 警報識別ＣＤ
            basicEntryBo.setKeihoSibtCd(dataBo.getKeihoSibtCd());
            // 警報識別詳細ＣＤ
            basicEntryBo.setKeihoSistCd(dataBo.getKeihoSistCd());
            // 対応分類CD
            basicEntryBo.setTaioubunruiCd(dataBo.getTaioubunruiCd());
            // 対応分類名称
            basicEntryBo.setTaioubunruiNm(cnvStringCodetoNull(dataBo.getTaioubunruiCd(), dataBo.getTaioubunruiNm()));
        }
        // CWK2-0127PT2 追加終了
    }

    /**
     * <p>[概 要] 一般遠隔制御の編集を行うクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param basicEntryBo 編集用オブジェクト
     * @param dataBo 画面表示用オブジェクト
     */
    private void getIpanRemcontlEdit(SComSupportBasicEntryBO basicEntryBo, EventHistorySrchDataBO dataBo) {

        // ブロック支店CD
        basicEntryBo.setSitenCd(dataBo.getSitenCd());
        // 県域支店CD
        basicEntryBo.setEigyoCd(dataBo.getEigyoCd());
        // サービスセンタCD
        basicEntryBo.setScCd(dataBo.getScCd());
        // ビルID
        basicEntryBo.setBillId(dataBo.getBillId());
        // ビル名称
        basicEntryBo.setBillNm(cnvStringCodetoNull(
                dataBo.getBillId(), dataBo.getBillRid(), dataBo.getBillNm()));
        // 設置フロアCD
        basicEntryBo.setFloorCd(dataBo.getFloorCd());
        // 設置フロア名称
        basicEntryBo.setFloorNm(cnvStringCodetoNull(dataBo.getFloorCd(), dataBo.getFloorNm()));
        // 監視装置ID
        basicEntryBo.setSotiId(dataBo.getSotiId());
        // 監視装置名称(個別)
        basicEntryBo.setSotNm2(cnvStringCodetoNull(
                dataBo.getSotiId(), dataBo.getSotiRid(), dataBo.getSotNm2()));
        // 号器
        basicEntryBo.setGoki(dataBo.getGoki());
        // 資産管理会社CD（装置）
        basicEntryBo.setSisnkaiSoCd(dataBo.getSisnkaiSoCd());
        // 資産管理会社名称（装置）
        basicEntryBo.setSisnkaiTaNm(cnvStringCodetoNull(dataBo.getSisnkaiSoCd(), dataBo.getSisnkaiNmSet()));
        // 資産管理事業所CD
        basicEntryBo.setSisnjgshCd(dataBo.getSisnjgshCd());
        // 資産管理事業所名称
        basicEntryBo.setSisnjgshNm(cnvStringCodetoNull(
                dataBo.getSisnjgshCd(), dataBo.getSisnjgshRid(), dataBo.getSisnjgshNm()));

        // 対応装置名称
        basicEntryBo.setTaiouSotNm(cnvStringCodetoNull(dataBo.getSotiId(), dataBo.getSotNm1()));
        // 対応内容
        basicEntryBo.setTaiouNaiyo(getGeneralRemoteOperaTaiouNaiyo(dataBo));
        // 自社名称
        basicEntryBo.setJisya(dataBo.getKaisyaNm());
        // 自部門名称
        basicEntryBo.setJiBmn(dataBo.getBusyoNm());
        // 対応者名称
        basicEntryBo.setTaiouNm(dataBo.getTantosyaNm());

        // ブロック支店履歴ID
        basicEntryBo.setSitenRid(dataBo.getSitenRid());
        // 県域支店履歴ID
        basicEntryBo.setEigyoRid(dataBo.getEigyoRid());
        // サービスセンタ履歴ID
        basicEntryBo.setScRid(dataBo.getScRid());
        // ビル履歴ID
        basicEntryBo.setBillRid(dataBo.getBillRid());
        // 監視装置履歴ID
        basicEntryBo.setKsouchiRid(dataBo.getSotiRid());
        // 資産管理会社履歴ID(ビル)
        basicEntryBo.setSisnkaiBkRid(dataBo.getSisnkaiBkRid());
        // 対応分類名称
        basicEntryBo.setTaioubunruiNm(cnvStringCodetoNull(dataBo.getTaioubunruiCd(), dataBo.getTaioubunruiNm()));
        // 資産管理会社履歴ID(装置)
        basicEntryBo.setSisnkaiSoRid(dataBo.getSisnkaiSoRid());
        // 資産管理事業所履歴ID
        basicEntryBo.setSisnjgshRid(dataBo.getSisnjgshRid());
        // CWK2-0097MA 追加開始
        // 資産管理会社CD(ビル)
        basicEntryBo.setSisnkaiBiCd(dataBo.getSisnkaiBiCd());
        // CWK2-0097MA 追加終了
    }

    /**
     * <p>[概 要] ＭＡＣＳ遠隔制御の編集を行うクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param basicEntryBo 編集用オブジェクト
     * @param dataBo 画面表示用オブジェクト
     */
    private void getMacsRemcontlEdit(SComSupportBasicEntryBO basicEntryBo, EventHistorySrchDataBO dataBo) {

        // ブロック支店CD
        basicEntryBo.setSitenCd(dataBo.getSitenCd());
        // 県域支店CD
        basicEntryBo.setEigyoCd(dataBo.getEigyoCd());
        // サービスセンタCD
        basicEntryBo.setScCd(dataBo.getScCd());
        // ビルID
        basicEntryBo.setBillId(dataBo.getBillId());
        // ビル名称
        basicEntryBo.setBillNm(cnvStringCodetoNull(
                dataBo.getBillId(), dataBo.getBillRid(), dataBo.getBillNm()));
        // 設置フロアCD
        basicEntryBo.setFloorCd(dataBo.getFloorCd());
        // 設置フロア名称
        basicEntryBo.setFloorNm(cnvStringCodetoNull(dataBo.getFloorCd(), dataBo.getFloorNm()));
        // 監視装置ID
        basicEntryBo.setSotiId(dataBo.getSotiId());
        // 監視装置名称(個別)
        basicEntryBo.setSotNm2(cnvStringCodetoNull(
                dataBo.getSotiId(), dataBo.getSotiRid(), dataBo.getSotNm2()));
        // 号器
        basicEntryBo.setGoki(dataBo.getGoki());
        // 資産管理会社CD（装置）
        basicEntryBo.setSisnkaiSoCd(dataBo.getSisnkaiSoCd());
        // 資産管理会社名称（装置）
        basicEntryBo.setSisnkaiTaNm(cnvStringCodetoNull(dataBo.getSisnkaiSoCd(), dataBo.getSisnkaiNmSet()));
        // 資産管理事業所CD
        basicEntryBo.setSisnjgshCd(dataBo.getSisnjgshCd());
        // 資産管理事業所名称
        basicEntryBo.setSisnjgshNm(cnvStringCodetoNull(
                dataBo.getSisnjgshCd(), dataBo.getSisnjgshRid(), dataBo.getSisnjgshNm()));

        // 対応装置名称
        basicEntryBo.setTaiouSotNm(cnvStringCodetoNull(dataBo.getSotiId(), dataBo.getSotNm1()));
        // 対応内容
        basicEntryBo.setTaiouNaiyo(getMACSEqipOperaTaiouNaiyo(dataBo));
        // 自社名称
        basicEntryBo.setJisya(dataBo.getKaisyaNm());
        // 自部門名称
        basicEntryBo.setJiBmn(dataBo.getBusyoNm());
        // 対応者名称
        basicEntryBo.setTaiouNm(dataBo.getTantosyaNm());

        // ブロック支店履歴ID
        basicEntryBo.setSitenRid(dataBo.getSitenRid());
        // 県域支店履歴ID
        basicEntryBo.setEigyoRid(dataBo.getEigyoRid());
        // サービスセンタ履歴ID
        basicEntryBo.setScRid(dataBo.getScRid());
        // ビル履歴ID
        basicEntryBo.setBillRid(dataBo.getBillRid());
        // 監視装置履歴ID
        basicEntryBo.setKsouchiRid(dataBo.getSotiRid());
        // 資産管理会社履歴ID(ビル)
        basicEntryBo.setSisnkaiBkRid(dataBo.getSisnkaiBkRid());
        // 対応分類名称
        basicEntryBo.setTaioubunruiNm(cnvStringCodetoNull(dataBo.getTaioubunruiCd(), dataBo.getTaioubunruiNm()));
        // 資産管理会社履歴ID(装置)
        basicEntryBo.setSisnkaiSoRid(dataBo.getSisnkaiSoRid());
        // 資産管理事業所履歴ID
        basicEntryBo.setSisnjgshRid(dataBo.getSisnjgshRid());
        // CWK2-0097MA 追加開始
        // 資産管理会社CD(ビル)
        basicEntryBo.setSisnkaiBiCd(dataBo.getSisnkaiBiCd());
        // CWK2-0097MA 追加終了
    }

    /**
     * <p>[概 要] 履歴情報から対応区分を設定するクラスです。</p>
     * <p>[詳 細] 画面上の履歴情報から対応区分を設定する為の履歴情報を設定します。</p>
     * <p>[備 考] 条件に一致しない場合は、その他を設定します。</p>
     * @param dataBo 画面表示用オブジェクト
     * @return 対応区分
     */
    private int getInsTaiouKbn(EventHistorySrchDataBO dataBo) {

        // 対応区分ＣＤです。
        // 遠隔制御の場合です。
        if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_ENKAKU) {
            // その他を設定します。
            return TaiouKbnConstants.ELSE;
        // 警報の場合です。
        } else if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_KEIHO) {
            // 試験情報の場合です。
            if (dataBo.getKeihousbtCd() == KeihouSbtCdConstants.DT) {
                // その他を設定します。
                return TaiouKbnConstants.ELSE;
            } else {
                // 発生の場合です。
                if (dataBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                    // 警報発生を設定します。
                    return TaiouKbnConstants.ALARM_GEN;
                // 復旧の場合です。
                } else if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                    // 警報復旧を設定します。
                    return TaiouKbnConstants.ALARM_REST;
                }
            }
        // 警報マスクの場合です。
        } else if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {
            // その他を設定します。
            return TaiouKbnConstants.ELSE;
        // 警報確認の場合です。
        } else if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_KAKUNIN) {
            // 警報確認を設定します。
            return TaiouKbnConstants.ALARM_CONFIRM;
        // 連絡・配信の場合です。
        } else if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_RENRAKU) {
            if (MHH.isDebug()) {
                MHH.debug("連絡区分 ＝ [" + dataBo.getRenrakuKbn() + "]");
                MHH.debug("連絡・配信種別ＣＤ ＝ [" + dataBo.getRenHaisnSbt() + "]");
            }
            // ０報連絡先
            if (dataBo.getRenHaisnSbt() == RenHaisnSbtConstants.ZEROHOU_CONTACT) {
                // ０報連絡を設定します。
                return TaiouKbnConstants.ZEROHOU_CONTACT;
            // 駆付け要請連絡
            } else if (dataBo.getRenHaisnSbt() == RenHaisnSbtConstants.KAKETUKE_RE) {
                // 駆付け要請を設定します。
                return TaiouKbnConstants.KAKETUKE_RE;
            // 情報連絡
            } else if (dataBo.getRenHaisnSbt() == RenHaisnSbtConstants.INFO_CONTACT) {
                // 情報連絡を設定します。
                return TaiouKbnConstants.INFO_CONTACT;
            // 情報配信
            } else if (dataBo.getRenHaisnSbt() == RenHaisnSbtConstants.INFO_PUBLISH) {
                // 情報配信を設定します。
                return TaiouKbnConstants.INFO_PUBLISH;
            // 電力会社連絡
            } else if (dataBo.getRenHaisnSbt() == RenHaisnSbtConstants.REN_DEN) {
                // 電力会社連絡を設定します。
                return TaiouKbnConstants.REN_DEN;
            // 終報連絡先
            } else if (dataBo.getRenHaisnSbt() == RenHaisnSbtConstants.REN_END_CONTACT) {
                // 終報連絡を設定します。
                return TaiouKbnConstants.REN_END_CONTACT;
            // お客様連絡先
            } else if (dataBo.getRenHaisnSbt() == RenHaisnSbtConstants.CUSTOMER_SRCH) {
                // お客様連絡を設定します。
                return TaiouKbnConstants.CUSTOMER_SRCH;
            // メーカ連絡
            } else if (dataBo.getRenHaisnSbt() == RenHaisnSbtConstants.MAKERREN) {
                // メーカ連絡を設定します。
                return TaiouKbnConstants.MAKERREN;
            }
        }
        // その他の場合はそのまま設定します。
        return dataBo.getTaiouKbn();
    }
    /**
     * <p>[概 要] コードがnullの場合に？や－の文字列をnullに変換します。</p>
     * <p>[詳 細] 対応履歴登録時の為の逆コンバータ。</p>
     * <p>[備 考] 逆ハイフンハテナ対応。</p>
     * @param code 判断用のコード文字列
     * @param val 変換対象の文字列
     * @return 変換後の文字列
     */
    private String cnvStringCodetoNull(String code, String val) {

        if (code == null || code.equals("")) {
            val = null;
        }
        return val;
    }

    /**
     * <p>[概 要] 警報履歴項目(試験情報)の対応内容を取得します。</p>
     * <p>[詳 細] 警報の試験情報の場合です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @return 対応内容の文字列
     */
    private String getAlarmHistoryDTTaiouNaiyo(EventHistorySrchDataBO dataBo) {

        // イベント種別格納用です。
        String strEventNaiyo = "";

        // 状態区分CDが設定日時「0」の場合
        if (dataBo.getJyotaiKbnCd() == JyotaiKbnCdConstants.SETUP) {

            strEventNaiyo = "警報マスク開始";
        // 上記以外の場合(状態区分CDが解除日時「1」の場合)
        } else if (dataBo.getJyotaiKbnCd() == JyotaiKbnCdConstants.CANCEL) {

            strEventNaiyo = "警報マスク終了";
        }

        // イベント種別を返却
        return strEventNaiyo;
    }

    /**
     * <p>[概 要] 一般遠隔制御項目の対応内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 一般遠隔制御項目を格納したBO
     * @return 対応内容の文字列
     */
    private String getGeneralRemoteOperaTaiouNaiyo(EventHistorySrchDataBO dataBo) {

        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        // 制御項目を設定します。
        strbNaiyo.append("一般設備制御").append(STR_RETURN);
        strbNaiyo.append("制御項目").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getSeigyokomoku(), 11));

        return strbNaiyo.toString();
    }

    /**
     * <p>[概 要] MACS空調設備制御項目の対応内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo MACS空調設備制御項目を格納したBO
     * @return 対応内容の文字列
     */
    private String getMACSEqipOperaTaiouNaiyo(EventHistorySrchDataBO dataBo) {

        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        // 制御項目、制御区分を設定します。
        strbNaiyo.append("ＭＡＣＳ空調遠隔制御").append(STR_RETURN);
        strbNaiyo.append("制御項目").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getSeigyokomoku(), 11));
        strbNaiyo.append(STR_RETURN);
        // ゾーン番号、ユニット番号を設定します。
        strbNaiyo.append("ゾーン番号").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getZoneNo(), 1));
        strbNaiyo.append(STR_RETURN);
        strbNaiyo.append("ユニット番号").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getUnitNo(), 2));
        strbNaiyo.append(STR_RETURN);

        // 運転モードを設定します。
        strbNaiyo.append("運転モード").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getUntnCd(),
                EventHistoryDispFormat.getConstValue(UNTN_CD_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getUntnCd())), 10));
        strbNaiyo.append(STR_RETURN);

        // 温度設定値（設定）を設定します。
        strbNaiyo.append("温度設定値").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getOndoSet(), 3));

        // イベント種別を返します
        return strbNaiyo.toString();
    }


    /**
     * <p>[概 要] 端末共通情報のユーザー名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応内容の文字列
     */
    private String getClientUserNm() {
        String strReturn = "";

        if (clientInfo.getPersonalUserName() != null) {
            strReturn = clientInfo.getPersonalUserName();
        } else {
            strReturn = clientInfo.getUserName();
        }
            return strReturn;
    }

    /**
     * <p>[概 要] コードがnullの場合に？や－の文字列をnullに変換します。</p>
     * <p>[詳 細] 対応履歴登録時の為の逆コンバータ。</p>
     * <p>[備 考] 逆ハイフンハテナ対応。</p>
     * @param code 判断用のコード文字列
     * @param rcode 判断用の履歴コード数値
     * @param val 変換対象の文字列
     * @return 変換後の文字列
     */
    private String cnvStringCodetoNull(String code, long rcode, String val) {

        if (code == null || code.equals("")) {
            val = null;
        } else if (rcode == NullValueConstants.LONG_NULL) {
            val = null;
        }
        return val;
    }

    /**
     * <p>[概 要] コードがnullの場合に？や－の文字列をnullに変換します。</p>
     * <p>[詳 細] 対応履歴登録時の為の逆コンバータ。</p>
     * <p>[備 考] 逆ハイフンハテナ対応。</p>
     * @param code 判断用のコード数値
     * @param rcode 判断用の履歴コード数値
     * @param val 変換対象の文字列
     * @return 変換後の文字列
     */
    private String cnvStringCodetoNull(int code, long rcode, String val) {

        if (code == NullValueConstants.INT_NULL) {
            val = null;
        } else if (rcode == NullValueConstants.LONG_NULL) {
            val = null;
        }
        return val;
    }

    /**
     * <p>[概 要] コードがnullの場合に？や－の文字列をnullに変換します。</p>
     * <p>[詳 細] 対応履歴登録時の為の逆コンバータ。</p>
     * <p>[備 考] 逆ハイフンハテナ対応。</p>
     * @param code 判断用のコード数値
     * @param val 変換対象の文字列
     * @return 変換後の文字列
     */
    private String cnvStringCodetoNull(int code, String val) {

        if (code == NullValueConstants.INT_NULL) {
            val = null;
        }
        return val;
    }

    /**
     * <p>[概 要] コードがnullの場合に？や－の文字列をnullに変換します。</p>
     * <p>[詳 細] 対応履歴登録時の為の逆コンバータ。</p>
     * <p>[備 考] 逆ハイフンハテナ対応の手入力用。</p>
     * @param val 変換対象の文字列
     * @return 変換後の文字列
     */
    private String cnvStringNmtoNullHand(String val) {

        // CWK2-0040SI4 修正開始
//        if (val == null || val.equals("")) {
//            // 文字列にー？がある場合はnullにして返す
//            if (val.indexOf(STR_NULL) != -1
//                    || val.indexOf(STR_NO_DATA) != -1) {
//                val = null;
//            }
//        }

        if (val != null) {
            // ブランク削除
            val = val.trim();
            // 文字列にー？がある場合はnullにして返す
            if (val.length() == 1
                && (val.equals(STR_NULL) || val.equals(STR_NO_DATA))) {
                val = null;
            }
        }
        // CWK2-0040SI4 修正終了

        return val;
    }

}
/*
 * $Log: SupportHistoryAddEdit.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */