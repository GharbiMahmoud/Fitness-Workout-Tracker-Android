package uvt.tp.projet;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;

import java.util.List;

public class TipAdapter extends ArrayAdapter<TipItem> {

    public TipAdapter(Context context, List<TipItem> items) {
        super(context, 0, items);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_tip, parent, false);
        }

        TipItem item = getItem(position);

        TextView tvTitle = convertView.findViewById(R.id.tvTipTitle);
        TextView tvDesc  = convertView.findViewById(R.id.tvTipDesc);
        ShapeableImageView ivTipImage = convertView.findViewById(R.id.ivTipImage);

        tvTitle.setText(item.getTitle());
        tvDesc.setText(item.getDescription());

        Glide.with(getContext())
                .load(item.getImageRes())
                .centerCrop()
                .into(ivTipImage);

        return convertView;
    }
}