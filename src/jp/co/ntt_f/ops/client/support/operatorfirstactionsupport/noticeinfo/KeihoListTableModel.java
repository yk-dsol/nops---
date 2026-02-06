package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;

/**
 * <p>[概 要] 警報ペインへ表示する情報をアラーム通知管理からテーブルデータへ変換するクラス。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 方頴慧 初版
 */
public class KeihoListTableModel extends DefaultTableModel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoListTableModel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * アラーム通知警報リストです。
     */
    private List keihoList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnNames テーブルヘッダ
     */
    public KeihoListTableModel(String[] columnNames) {
        super(columnNames, 0);
        keihoList = new ArrayList();
    }

    /**
     * <p>[概 要] 警報ペインのテーブル件数を返すです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報件数
     */
    public int getRowCount() {

        if (keihoList != null && keihoList.size() > 0) {
            return keihoList.size();
        }
        return 0;
    }

    /**
     * <p>[概 要] 警報ペインのテーブル表示内容を返すです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row テーブル行
     * @param col テーブル列
     * @return 警報表示内容
     */
    public Object getValueAt(int row, int col) {

        StringBuffer temp = new StringBuffer();
        if (keihoList != null && keihoList.size() > 0) {
            KeihoOfAlarm alarm = (KeihoOfAlarm) keihoList.get(row);
              if (col == 0) {
                  // 県域、ＳＣ表示カラム
                  temp.append("<HTML>");
                  temp.append(alarm.getEigyoNm() + "<BR>");
                  temp.append(alarm.getScNm() + "</HTML>");
                  return temp.toString();

              } else if (col == 1) {
                  // ビル名称、フロア表示カラム
                  temp.append("<HTML>");
                  temp.append(alarm.getBillRk() + alarm.getBillNm() + "<BR>");
                  temp.append("　" + alarm.getFloorNm() + "</HTML>");
                  return temp.toString();

              } else if (col == 2) {
                  // ビル特異情報アイコン表示カラム
                  return new Boolean(alarm.isBillTokuiFlg());

              } else if (col == 3) {
                  temp.append("<HTML>");
                  temp.append(StringUtil.rightPadding(alarm.getSotNm1(), "　", 30));
                  temp.append("　");
                  temp.append(StringUtil.replace(StringUtil.leftPadding(alarm.getGoki(), " ", 4), " ", "&nbsp;")); // 右寄せ必要
                  temp.append("<BR>");
                  if (alarm.getSotNm2() != null) {
                      temp.append(alarm.getSotNm2());
                  } else {
                      temp.append(" ");
                  }
                  temp.append("</HTML>");
                  return temp.toString();

              } else if (col == 4) {
                  // 装置特異情報アイコン表示カラム
                  return new Boolean(alarm.isSotiTokuiFlg());

              } else if (col == 5) {
                  temp.append("<HTML>");
                  temp.append(alarm.getKeihousbtNm() + "<BR>");
                  temp.append(alarm.getKeihouNm() + "</HTML>");
                  return temp.toString();

              } else if (col == 6) {
                  // 警報特異情報アイコン表示カラム
                  return new Boolean(alarm.isKeihoTokuiFlg());

              } else if (col == 7) {
                  // 通知日時表示カラム
                  return NoticeInfoFormatUtil.formatDate(alarm.getNoticeTime());

              } else {
                  return temp.toString();
              }
        }
        return temp.toString();

    }

    /**
     * <p>[概 要] 警報ペインのテーブル行表示内容の情報を返すです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index テーブル行
     * @return テーブル行内容情報
     */
    public KeihoOfAlarm getKeihoOfAlarm(int index) {

        if (keihoList != null && keihoList.size() > 0) {
            return (KeihoOfAlarm) keihoList.get(index);
        }
        return null;
    }

    /**
     * <p>[概 要] 警報リスト初期化。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newList 初期化リスト
     */
    public void initList(List newList) {

        keihoList.clear();
        if (newList != null) {
            keihoList.addAll(newList);
        }
    }
}
/*
 * $Log: KeihoListTableModel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */